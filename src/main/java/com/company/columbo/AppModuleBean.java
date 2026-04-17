package com.company.columbo;

import java.util.Objects;

public class AppModuleBean {

    private String appId;
    private String moduleId;

    public String getAppId() {
        return appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getModuleId() {
        return moduleId;
    }

    public void setModuleId(String moduleId) {
        this.moduleId = moduleId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AppModuleBean that = (AppModuleBean) o;
        return Objects.equals(appId, that.appId) &&
                Objects.equals(moduleId, that.moduleId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(appId, moduleId);
    }

    @Override
    public String toString() {
        return "AppModuleBean{" +
                "appId='" + appId + '\'' +
                ", moduleId='" + moduleId + '\'' +
                '}';
    }
}
