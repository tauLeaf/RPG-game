package tau.game.logger;

import tau.game.logger.formatter.LogFormatter;

import java.io.IOException;

public interface Logger {
    void log(LogEvent logEvent);
    void setFormatter(LogFormatter logFormatter);
}
