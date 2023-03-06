package lombok.tostring;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ToStringEx {

    public static void main(String[] args) {
        ToStringAndAllArgsConst a = new ToStringAndAllArgsConst("Hello World!", 999);
        log.info(a.toString());
        DataOnly b = new DataOnly();
        b.setAttribute1("Hello World!");
        b.setAttribute2(999);
        log.info(b.toString());
        GsonAndAllArgsConst c = new GsonAndAllArgsConst("Hello World!", 999);
        log.info(c.toString());
        WriteValueAsStringAndAllArgs d = new WriteValueAsStringAndAllArgs("Hello World!", 999);
        log.info(d.toString());
    }

}



