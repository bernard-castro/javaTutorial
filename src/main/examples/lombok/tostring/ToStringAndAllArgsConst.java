package lombok.tostring;

import lombok.AllArgsConstructor;
import lombok.ToString;

@ToString
@AllArgsConstructor
class ToStringAndAllArgsConst {
    private String attribute1 = "Hello World!";
    private int attribute2 = 999;
}
