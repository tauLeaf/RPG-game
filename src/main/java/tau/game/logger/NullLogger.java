package tau.game.logger;

import tau.game.logger.formatter.LogFormatter;

public class NullLogger implements Logger {
    @Override
    public String log(LogEvent logEvent) {
        return "";
    }

    @Override
    public void setFormatter(LogFormatter logFormatter) {

    }
}
