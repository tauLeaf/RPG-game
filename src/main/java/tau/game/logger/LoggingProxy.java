package tau.game.logger;

import tau.game.logger.formatter.LogFormatter;

public class LoggingProxy implements Logger {
    Logger currentLogger;
    LogFormatter logFormatter;

    @Override
    public String log(LogEvent logEvent) {
        return "";
    }

    @Override
    public void setFormatter(LogFormatter logFormatter) {

    }

    public void setLogger(Logger logger) {
        currentLogger = logger;
    }
}
