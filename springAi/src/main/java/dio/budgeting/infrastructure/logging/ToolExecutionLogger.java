package dio.budgeting.infrastructure.logging;

import java.time.Duration;
import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class ToolExecutionLogger {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ToolExecutionLogger.class);

    public long start(String toolName) {

        long startTime = System.currentTimeMillis();

        LOGGER.info("""

                ==================================================
                Spring AI Tool - INÍCIO
                Tool......: {}
                Data/Hora.: {}
                ==================================================
                """, toolName, LocalDateTime.now());

        return startTime;
    }

    public void success(String toolName, long startTime) {

        long duration = System.currentTimeMillis() - startTime;

        LOGGER.info("""

                ==================================================
                Spring AI Tool - SUCESSO
                Tool......: {}
                Duração...: {} ms
                Data/Hora.: {}
                ==================================================
                """, toolName, duration, LocalDateTime.now());
    }

    public void error(String toolName, long startTime, Exception exception) {

        long duration = System.currentTimeMillis() - startTime;

        LOGGER.error("""

                ==================================================
                Spring AI Tool - ERRO
                Tool......: {}
                Duração...: {} ms
                Data/Hora.: {}
                Mensagem..: {}
                ==================================================
                """,
                toolName,
                duration,
                LocalDateTime.now(),
                exception.getMessage(),
                exception);
    }
}
