package alvitogamestore.logging;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggerTest {
    private static final Logger log = LoggerFactory.getLogger(LoggerTest.class);

    @Test
    void create() {
        System.out.println("Hello Logger");
        log.info("Hello Logger");
        System.out.println("Selamat Belajar Java Logging");
        log.info("Selamat Belajar Java Logging");
    }
}
