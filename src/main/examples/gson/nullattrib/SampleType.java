package gson.nullattrib;

import javax.annotation.processing.Generated;

public enum SampleType {
    TYPE_1("TYPE_1", "TYPE_1"),
    TYPE_2("TYPE_2", "TYPE_2"),
    TYPE_3("TYPE_3", "TYPE_3");

    private String connectionType;
    private String description;

    private SampleType(String connectionType, String description) {
        this.connectionType = connectionType;
        this.description = description;
    }

    public String getConnectionType() {
        return this.connectionType;
    }

    public String getDescription() {
        return this.description;
    }
}