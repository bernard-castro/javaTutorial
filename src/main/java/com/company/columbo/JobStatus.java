package com.company.columbo;

import java.sql.Timestamp;
import java.util.Date;
import java.util.TimeZone;

public class JobStatus {

    private Integer appId;
    private String JobId;
    private String sparkappid;
    private String jobname;
    private String jobsubmitedby;
    private String status;
    private Date jobStarttime;
    private Date jobEndtime;
    private Date jobIntervalStarttime;
    private Date jobIntervalEndtime;
    private Integer ModuleId;
    private boolean retro;
    private boolean monitored;

    public boolean isRetro() {
        return retro;
    }

    public void setRetro(boolean retro) {
        this.retro = retro;
    }

    public Integer getModuleId() {
        return ModuleId;
    }

    public void setModuleId(Integer moduleId) {
        ModuleId = moduleId;
    }

    public Integer getAppId() {
        return appId;
    }

    public void setAppId(Integer appId2) {
        this.appId = appId2;
    }

    public String getJobId() {
        return JobId;
    }

    public void setJobId(String jobId) {
        JobId = jobId;
    }

    public String getSparkappid() {
        return sparkappid;
    }

    public void setSparkappid(String sparkappid) {
        this.sparkappid = sparkappid;
    }

    public String getJobname() {
        return jobname;
    }

    public void setJobname(String jobname) {
        this.jobname = jobname;
    }

    public String getJobsubmitedby() {
        return jobsubmitedby;
    }

    public void setJobsubmitedby(String jobsubmitedby) {
        this.jobsubmitedby = jobsubmitedby;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getJobStarttime() {
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        if (jobStarttime != null) {
            return new Timestamp(jobStarttime.getTime());
        }
        return null;
    }

    public void setJobStarttime(Date jobStarttime) {
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));

        if (jobStarttime != null) {
            this.jobStarttime = new Timestamp(jobStarttime.getTime());
        }
    }

    public Date getJobEndtime() {
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        if (jobEndtime != null) {
            return new Timestamp(jobEndtime.getTime());
        }
        return null;
    }

    public void setJobEndtime(Date jobEndtime) {
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));

        if (jobEndtime != null) {
            this.jobEndtime = new Timestamp(jobEndtime.getTime());
        }
    }

    public Date getJobIntervalStarttime() {
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        if (jobIntervalStarttime != null) {
            return new Timestamp(jobIntervalStarttime.getTime());
        }
        return null;
    }

    public void setJobIntervalStarttime(Date jobIntervalStarttime) {
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));

        if (jobIntervalStarttime != null) {
            this.jobIntervalStarttime = new Timestamp(jobIntervalStarttime.getTime());
        }
    }

    public Date getJobIntervalEndtime() {
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        if (jobIntervalEndtime != null) {
            return new Timestamp(jobIntervalEndtime.getTime());
        }
        return null;
    }

    public void setJobIntervalEndtime(Date jobIntervalEndtime) {
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));

        if (jobIntervalEndtime != null) {
            this.jobIntervalEndtime = new Timestamp(jobIntervalEndtime.getTime());
        }
    }

    public boolean isMonitored() {
        return monitored;
    }

    public void setMonitored(boolean monitored) {
        this.monitored = monitored;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("JobStatus [appId=");
        builder.append(appId);
        builder.append(", JobId=");
        builder.append(JobId);
        builder.append(", sparkappid=");
        builder.append(sparkappid);
        builder.append(", jobname=");
        builder.append(jobname);
        builder.append(", jobsubmitedby=");
        builder.append(jobsubmitedby);
        builder.append(", status=");
        builder.append(status);
        builder.append(", jobStarttime=");
        builder.append(jobStarttime);
        builder.append(", jobEndtime=");
        builder.append(jobEndtime);
        builder.append(", jobIntervalStarttime=");
        builder.append(jobIntervalStarttime);
        builder.append(", jobIntervalEndtime=");
        builder.append(jobIntervalEndtime);
        builder.append(", ModuleId=");
        builder.append(ModuleId);
        builder.append(", retro=");
        builder.append(retro);
        builder.append(", monitored=");
        builder.append(monitored);
        builder.append("]");
        return builder.toString();
    }

}
