package alvitogamestore.logging;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LayoutTest {
    private static final Logger log = LoggerFactory.getLogger(LayoutTest.class);

    @Test
    void create() {
        log.trace("Trace");
        log.debug("Debug");
        log.info("Info");
        log.warn("Warn");
        log.error("Error");
    }
}
