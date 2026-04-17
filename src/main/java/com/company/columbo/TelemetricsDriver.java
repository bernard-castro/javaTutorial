package com.company.columbo;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import java.util.UUID;

import org.apache.commons.lang3.time.StopWatch;

public class TelemetricsDriver {

    private static String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    private static String DATE_TIME_ZONE = "UTC";

    public static void main(String[] args) {
        String sessionInterval = "-3";
        String retroJobIntervalArg = "1h";

        boolean retroFlag = true;
        String retroStartDate = "2018-10-10 00:00:00";
        String retroEndDate = "2018-10-11 00:00:00";
        String appIds = "[1111001_10]";

        List<AppModuleBean> appModuleBeans = new ArrayList<>();
        AppModuleBean appModuleBean = new AppModuleBean();
        appModuleBean.setAppId("1111001");
        appModuleBean.setModuleId("10");
        appModuleBeans.add(appModuleBean);

        // telemetryContext
        String keySpaceName = "telemetrics";
        String propertiesFilePath = "/ngs/app/columbot/telemetry-analytics/conf/telemetry-analytics.properties";
        String sparkJobName = "Columbo Tracer Retro Job";

        ArgumentsPojo pojo = new ArgumentsPojo();
        pojo.setAppModuleBeans(appModuleBeans);
        pojo.setSessionInterval(sessionInterval);

        String retroJobInterval = retroJobIntervalArg.substring(0, retroJobIntervalArg.length() - 1);
        pojo.setJobInterval(retroJobInterval);
        pojo.setMinuteInterval(false);

        pojo.setRetro(retroFlag);

        // retro processing
        String startDateTime = retroStartDate;
        LocalDateTime localDateTime = convertStringtoDate(startDateTime);
        localDateTime = localDateTime.plus(Integer.valueOf("1"), ChronoUnit.HOURS);

        String endDateTime = formatDateTimeHourMinutesToString(localDateTime);
        pojo.setEndDateTime(endDateTime);
        pojo.setStartDateTime(startDateTime);
        pojo.setRetroStartDate(retroStartDate);
        pojo.setRetroEndDate(retroEndDate);

        System.out.println("ArgumentsPojo:\n" + pojo);

        retroProcessing(pojo);
    }

    private static void retroProcessing(ArgumentsPojo pojo) {
        System.out.println("Begin retroProcessing");
        for (AppModuleBean bean : pojo.getAppModuleBeans()) {
            StopWatch appModuleTimer = new StopWatch();
            appModuleTimer.start();
            String appId = bean.getAppId();
            String moduleId = bean.getModuleId();
            String status = null;
            JobStatus jobStatus = null;

            String retroAppId = appId;
            AppSchemaPojo schemaPojo = constructAndGetSchemaByType(appId, moduleId);
            String endDateTime = pojo.getEndDateTime();
            String retroEndDate = pojo.getRetroEndDate();
            String retroStartDate = pojo.getRetroStartDate();
            String startDateTime = pojo.getStartDateTime();
            final String sessionInterval = pojo.getSessionInterval();

            // Persist job
            status = "STARTED";
            jobStatus = buildJobStatus(pojo.isRetro(), appId, moduleId, startDateTime, endDateTime, status);

            System.out.println("1startDateTime: " + startDateTime);
            System.out.println("1endDateTime: " + endDateTime);

            while (convertStringToDate(endDateTime).compareTo(convertStringToDate(retroEndDate)) <= 0) {

                schemaPojo.setStartDateTime(startDateTime);
                schemaPojo.setEndDateTime(endDateTime);
                status = "SUCCESS"; // core functioning
                System.out.println("run status: " + status);

                startDateTime = endDateTime;
                LocalDateTime innerLocalDt = new java.sql.Timestamp(convertStringToDate(startDateTime).getTime())
                        .toLocalDateTime();
                if (pojo.isMinuteInterval()) {
                    innerLocalDt = innerLocalDt.plus(Integer.valueOf(pojo.getJobInterval()), ChronoUnit.MINUTES);
                } else {
                    innerLocalDt = innerLocalDt.plus(Integer.valueOf(pojo.getJobInterval()), ChronoUnit.HOURS);
                }

                endDateTime = formatDateTimeHourMinutesToString(java.sql.Timestamp.valueOf(innerLocalDt));

                System.out.println("loop: startDateTime: " + startDateTime);
                System.out.println("loop: endDateTime: " + endDateTime);
                System.out.println(convertStringToDate(endDateTime).compareTo(convertStringToDate(retroEndDate)));

            }

        }
        System.out.println("End retroProcessing");
    }

    private static JobStatus buildJobStatus(boolean isRetro, String appId, String moduleId, String startDateTime,
                                            String endDateTime, String status) {
        JobStatus jobStatus = new JobStatus();
        jobStatus.setAppId(Integer.valueOf(appId));
        jobStatus.setModuleId(Integer.valueOf(moduleId));
        jobStatus.setJobId(UUID.randomUUID().toString());
        jobStatus.setJobsubmitedby("SparkUser");
        jobStatus.setSparkappid("SparkApplicationId");
        jobStatus.setJobname(!isRetro ? "Event Analytics - HOURLY JOB" : "Event Analytics - RETRO JOB");
        jobStatus.setJobStarttime(new Date());
        jobStatus.setJobIntervalStarttime(convertStringToDate(startDateTime));
        jobStatus.setJobIntervalEndtime(convertStringToDate(endDateTime));
        jobStatus.setStatus(status);
        jobStatus.setRetro(isRetro);
        return jobStatus;
    }

    private static final DateTimeFormatter formatDateTime = DateTimeFormatter.ofPattern(DATE_TIME_FORMAT);

    public static LocalDateTime convertStringtoDate(final String startDateTime) {
        return LocalDateTime.parse(startDateTime, formatDateTime.withZone(ZoneId.of(DATE_TIME_ZONE)));
    }

    private static final DateTimeFormatter formatDateHourMinutesZeroSeconds = DateTimeFormatter
            .ofPattern("yyyy-MM-dd HH:mm:00");

    private static String formatDateTimeHourMinutesToString(final LocalDateTime localDateTime) {
        ZonedDateTime zonedDateTime = localDateTime.atZone(ZoneId.of(DATE_TIME_ZONE));
        return zonedDateTime.format(formatDateHourMinutesZeroSeconds);
    }

    private static Date convertStringToDate(final String sDate) {
        final DateFormat formatter = new SimpleDateFormat(DATE_TIME_FORMAT);
        formatter.setTimeZone(TimeZone.getTimeZone(DATE_TIME_ZONE));
        Date date = null;
        try {
            date = formatter.parse(sDate);
        } catch (final ParseException e) {
            System.out.println(e.getMessage());
        }
        return date;
    }

    private static AppSchemaPojo constructAndGetSchemaByType(String appId, String moduleId) {
        AppSchemaPojo appSchemaPojo = new AppSchemaPojo();
        appSchemaPojo.setAppId(Integer.parseInt(appId));
        appSchemaPojo.setModuleId(Integer.parseInt(moduleId));
        appSchemaPojo.setAppType("Web");
        return appSchemaPojo;
    }

    private static String DATE_TIME_HOUR_MINUTE_FORMAT = "yyyy-MM-dd HH:mm:00";

    private static String formatDateTimeHourMinutesToString(final Date sDate) {
        final DateFormat formatter = new SimpleDateFormat(DATE_TIME_HOUR_MINUTE_FORMAT);
        formatter.setTimeZone(TimeZone.getTimeZone(DATE_TIME_ZONE));
        return formatter.format(sDate);
    }
}
