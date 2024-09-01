package stream.validation.conn.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import net.sf.oval.constraint.Size;

@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConnectionRequest {
    private String uuid;
    private String type;
    @Size(max = 24,message = "Max 24 characters are allowed for Primary Connection Name")
    private String name;
    private Long bandwidth;
    @JsonProperty("aSide")
    private SideNode aside;
    @JsonProperty("zSide")
    private SideNode zside;
    private String correlationId;
    private String source;
    private String subAccount;
}
