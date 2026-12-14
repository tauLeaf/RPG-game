package tau.game.logger;

import tau.game.logger.formatter.LogFormatter;

public class NullLogger implements Logger {
    @Override
    public void log(LogEvent logEvent) {

    }

    @Override
    public void setFormatter(LogFormatter logFormatter) {

    }
}
