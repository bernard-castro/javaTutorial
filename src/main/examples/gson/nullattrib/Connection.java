package gson.nullattrib;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
@JsonIgnoreProperties(
        ignoreUnknown = true
)
@JsonAutoDetect(
        fieldVisibility = JsonAutoDetect.Visibility.ANY,
        getterVisibility = JsonAutoDetect.Visibility.NONE,
        setterVisibility = JsonAutoDetect.Visibility.NONE
)
@JsonPropertyOrder({"type", "href", "uuid", "name", "bandwidth", "redundancy", "aSide", "zSide", "serviceInstance", "additionalInfo", "operation", "changeLog"})
@Data
public class Connection {
    private SampleType type;
    private String href;
    private String uuid;
    private String name;
    private String description;
    private String createdDate;
    private String createdDateTime;
    private String lastUpdatedDate;
    private String updatedDateTime;
    private Order order;

}