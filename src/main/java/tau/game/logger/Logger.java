package tau.game.logger;

import tau.game.logger.formatter.LogFormatter;

public interface Logger {
    void log(LogEvent logEvent);
    void setFormatter(LogFormatter logFormatter);
}
