package com.company.columbo;

public class AppSchemaPojo {
    private String eventCoreColumnFamily;
    private String sessionMetaCoreColumnFamily;
    private Integer appId;
    private Integer moduleId;
    private String appType;
    private ApplicationType applicationType;
    private String tempTableCoreEvents;
    private String tempTableCoreSessions;
    private String tempTableEvents;
    private String tempTableFilteredEvents;
    private String tempTableFilteredScreenEvents;
    private String tempTableHourlySessions;
    private String tempTableSessionDurations;
    private String startDateTime;
    private String endDateTime;
    private String sessionInterval;
    private String datePartitionFormat;
    private boolean loadPageWithSessionDurations;
    private boolean loadPages;
    private boolean loadJavascriptErrors;
    private boolean loadPerformanceTimings;

    public ApplicationType getApplicationType() {
        return applicationType;
    }

    public void setApplicationType(ApplicationType applicationType) {
        this.applicationType = applicationType;
    }

    public String getTempTableSessionDurations() {
        return tempTableSessionDurations;
    }

    public void setTempTableSessionDurations(String tempTableSessionDurations) {
        this.tempTableSessionDurations = tempTableSessionDurations;
    }

    public String getEventCoreColumnFamily() {
        return eventCoreColumnFamily;
    }

    public void setEventCoreColumnFamily(String eventCoreColumnFamily) {
        this.eventCoreColumnFamily = eventCoreColumnFamily;
    }

    public String getSessionMetaCoreColumnFamily() {
        return sessionMetaCoreColumnFamily;
    }

    public void setSessionMetaCoreColumnFamily(String sessionMetaCoreColumnFamily) {
        this.sessionMetaCoreColumnFamily = sessionMetaCoreColumnFamily;
    }

    public Integer getAppId() {
        return appId;
    }

    public void setAppId(Integer appId) {
        this.appId = appId;
    }

    public Integer getModuleId() {
        return moduleId;
    }

    public void setModuleId(Integer moduleId) {
        this.moduleId = moduleId;
    }

    public String getAppType() {
        return appType;
    }

    public void setAppType(String appType) {
        this.appType = appType;
    }

    public String getTempTableCoreEvents() {
        return tempTableCoreEvents;
    }

    public void setTempTableCoreEvents(String tempTableCoreEvents) {
        this.tempTableCoreEvents = tempTableCoreEvents;
    }

    public String getTempTableCoreSessions() {
        return tempTableCoreSessions;
    }

    public void setTempTableCoreSessions(String tempTableCoreSessions) {
        this.tempTableCoreSessions = tempTableCoreSessions;
    }

    public String getTempTableEvents() {
        return tempTableEvents;
    }

    public void setTempTableEvents(String tempTableEvents) {
        this.tempTableEvents = tempTableEvents;
    }

    public String getTempTableFilteredEvents() {
        return tempTableFilteredEvents;
    }

    public void setTempTableFilteredEvents(String tempTableFilteredEvents) {
        this.tempTableFilteredEvents = tempTableFilteredEvents;
    }

    public String getTempTableFilteredScreenEvents() {
        return tempTableFilteredScreenEvents;
    }

    public void setTempTableFilteredScreenEvents(String tempTableFilteredScreenEvents) {
        this.tempTableFilteredScreenEvents = tempTableFilteredScreenEvents;
    }

    public String getTempTableHourlySessions() {
        return tempTableHourlySessions;
    }

    public void setTempTableHourlySessions(String tempTableHourlySessions) {
        this.tempTableHourlySessions = tempTableHourlySessions;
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

    public String getSessionInterval() {
        return sessionInterval;
    }

    public void setSessionInterval(String sessionInterval) {
        this.sessionInterval = sessionInterval;
    }

    public String getDatePartitionFormat() {
        return datePartitionFormat;
    }

    public void setDatePartitionFormat(String datePartitionFormat) {
        this.datePartitionFormat = datePartitionFormat;
    }

    public boolean isLoadPageWithSessionDurations() {
        return loadPageWithSessionDurations;
    }

    public void setLoadPageWithSessionDurations(boolean loadPageWithSessionDurations) {
        this.loadPageWithSessionDurations = loadPageWithSessionDurations;
    }


    public boolean isLoadPages() {
        return loadPages;
    }

    public void setLoadPages(boolean loadPages) {
        this.loadPages = loadPages;
    }

    public boolean isLoadJavascriptErrors() {
        return loadJavascriptErrors;
    }

    public void setLoadJavascriptErrors(boolean loadJavascriptErrors) {
        this.loadJavascriptErrors = loadJavascriptErrors;
    }

    public boolean isLoadPerformanceTimings() {
        return loadPerformanceTimings;
    }

    public void setLoadPerformanceTimings(boolean loadPerformanceTimings) {
        this.loadPerformanceTimings = loadPerformanceTimings;
    }

    @Override
    public String toString() {
        return "AppSchemaPojo{" +
                " eventCoreColumnFamily='" + eventCoreColumnFamily + '\'' +
                ", sessionMetaCoreColumnFamily='" + sessionMetaCoreColumnFamily + '\'' +
                ", appId=" + appId +
                ", moduleId=" + moduleId +
                ", appType='" + appType + '\'' +
                ", applicationType=" + applicationType +
                ", tempTableCoreEvents='" + tempTableCoreEvents + '\'' +
                ", tempTableCoreSessions='" + tempTableCoreSessions + '\'' +
                ", tempTableEvents='" + tempTableEvents + '\'' +
                ", tempTableFilteredEvents='" + tempTableFilteredEvents + '\'' +
                ", tempTableFilteredScreenEvents='" + tempTableFilteredScreenEvents + '\'' +
                ", tempTableHourlySessions='" + tempTableHourlySessions + '\'' +
                ", tempTableSessionDurations='" + tempTableSessionDurations + '\'' +
                ", startDateTime='" + startDateTime + '\'' +
                ", endDateTime='" + endDateTime + '\'' +
                ", sessionInterval='" + sessionInterval + '\'' +
                ", datePartitionFormat='" + datePartitionFormat + '\'' +
                ", loadPageWithSessionDurations='" + loadPageWithSessionDurations + '\'' +
                ", loadPages='" + loadPages + '\'' +
                ", loadJavascriptErrors='" + loadJavascriptErrors + '\'' +
                ", loadPerformanceTimings='" + loadPerformanceTimings + '\'' +
                '}';
    }
}
