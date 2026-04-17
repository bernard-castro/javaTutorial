package com.company.columbo;

import java.util.Date;
import java.util.List;

public class ArgumentsPojo {

    private String startDateTime;
    private String endDateTime;
    private String retroEndDate;
    private String retroStartDate;
    private String jobInterval;
    private String sessionInterval;
    private Date jobStartTime;
    private boolean isRetro;
    private List<AppModuleBean> appModuleBeans;
    private boolean minuteInterval;

    public boolean isMinuteInterval() {
        return minuteInterval;
    }

    public void setMinuteInterval(boolean minuteInterval) {
        this.minuteInterval = minuteInterval;
    }

    public String getStartDateTime() {
        return startDateTime;
    }

    public void setStartDateTime(String startDateTime) {
        this.startDateTime = startDateTime;
    }

    public String getEndDateTime() {
        return endDateTime;
    }

    public void setEndDateTime(String endDateTime) {
        this.endDateTime = endDateTime;
    }

    public String getRetroEndDate() {
        return retroEndDate;
    }

    public void setRetroEndDate(String retroEndDate) {
        this.retroEndDate = retroEndDate;
    }

    public String getJobInterval() {
        return jobInterval;
    }

    public void setJobInterval(String jobInterval) {
        this.jobInterval = jobInterval;
    }

    public String getSessionInterval() {
        return sessionInterval;
    }

    public void setSessionInterval(String sessionInterval) {
        this.sessionInterval = sessionInterval;
    }

    public List<AppModuleBean> getAppModuleBeans() {
        return appModuleBeans;
    }

    public void setAppModuleBeans(List<AppModuleBean> appModuleBeans) {
        this.appModuleBeans = appModuleBeans;
    }

    public String getRetroStartDate() {
        return retroStartDate;
    }

    public void setRetroStartDate(String retroStartDate) {
        this.retroStartDate = retroStartDate;
    }

    public Date getJobStartTime() {
        return jobStartTime;
    }

    public void setJobStartTime(Date jobStartTime) {
        this.jobStartTime = jobStartTime;
    }

    public boolean isRetro() {
        return isRetro;
    }

    public void setRetro(boolean retro) {
        isRetro = retro;
    }

    @Override
    public String toString() {
        return "ArgumentsPojo{" +
                "startDateTime='" + startDateTime + '\'' +
                ", endDateTime='" + endDateTime + '\'' +
                ", retroEndDate='" + retroEndDate + '\'' +
                ", retroStartDate='" + retroStartDate + '\'' +
                ", jobInterval='" + jobInterval + '\'' +
                ", sessionInterval='" + sessionInterval + '\'' +
                ", jobStartTime=" + jobStartTime +
                ", isRetro=" + isRetro +
                ", appModuleBeans=" + appModuleBeans +
                '}';
    }
}
