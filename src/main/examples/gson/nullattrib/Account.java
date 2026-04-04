package gson.nullattrib;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
@JsonIgnoreProperties(
    ignoreUnknown = true
)
@Data
public class Account {
    private String accountName;
    private String accountNumber;
    private Long orgId;

}