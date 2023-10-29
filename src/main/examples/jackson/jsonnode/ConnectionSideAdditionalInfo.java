package jackson.jsonnode;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public class ConnectionSideAdditionalInfo {
    @JsonProperty("key")
    private String key;
    @JsonProperty("value")
    private String value;

    public ConnectionSideAdditionalInfo() {
    }

    public ConnectionSideAdditionalInfo key(String key) {
        this.key = key;
        return this;
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public ConnectionSideAdditionalInfo value(String value) {
        this.value = value;
        return this;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o != null && this.getClass() == o.getClass()) {
            ConnectionSideAdditionalInfo connectionSideAdditionalInfo = (ConnectionSideAdditionalInfo) o;
            return Objects.equals(this.key, connectionSideAdditionalInfo.key) && Objects.equals(this.value, connectionSideAdditionalInfo.value);
        } else {
            return false;
        }
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.key, this.value});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ConnectionSideAdditionalInfo {\n");
        sb.append("    key: ").append(this.toIndentedString(this.key)).append("\n");
        sb.append("    value: ").append(this.toIndentedString(this.value)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(Object o) {
        return o == null ? "null" : o.toString().replace("\n", "\n    ");
    }
}
