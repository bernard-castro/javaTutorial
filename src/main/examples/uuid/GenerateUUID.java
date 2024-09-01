package uuid;

import lombok.extern.slf4j.Slf4j;

import java.util.UUID;

@Slf4j
public class GenerateUUID {
    public static final void main(String... aArgs) {
        // generate random UUIDs
        log.info("UUID One: {}", UUID.randomUUID());
        log.info("UUID Two: {}", UUID.randomUUID());
    }

}
