package alvitogamestore.logging;

import org.junit.jupiter.api.Test;
import org.slf4j.MDC;

import java.util.UUID;

public class MappedDiagnosticContextTest {
    @Test
    void create() {
        String requestId = UUID.randomUUID().toString();

        MDC.put("requestId", requestId);

        MyController controller = new MyController(new MyService(new MyRepository()));
        controller.save();

        MDC.remove("requestId");
    }

    @Test
    void multiThread() throws InterruptedException {
        MyController controller = new MyController(new MyService(new MyRepository()));

        for (int i = 0; i < 10; i++) {
            new Thread(() -> {
                String requestId = UUID.randomUUID().toString();

                MDC.put("requestId", requestId);

                controller.save();

                MDC.remove("requestId");
            }).start();
        }

        Thread.sleep(1000);
    }
}
