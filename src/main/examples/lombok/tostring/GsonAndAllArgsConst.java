package lombok.tostring;

import com.google.gson.Gson;
import lombok.AllArgsConstructor;

@AllArgsConstructor
class GsonAndAllArgsConst {
    private String attribute1;
    private int attribute2;
    public String toString() {
        return new Gson().toJson(this);
    }
}