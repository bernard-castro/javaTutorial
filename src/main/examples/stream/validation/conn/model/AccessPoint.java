package stream.validation.conn.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonPropertyOrder({"authenticationKey", "peeringType", "sellerRegion", "location", "providerConnectionId"})
public class AccessPoint {
    private String authenticationKey;
    private String peeringType;
    private String sellerRegion;
    private Location location;
    private String providerConnectionId;
}
