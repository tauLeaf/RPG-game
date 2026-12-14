package tau.game.logger;

import tau.game.logger.formatter.LogFormatter;

public class ConsoleLogger implements Logger {
    @Override
    public String log(LogEvent logEvent) {
        return "";
    }

    @Override
    public void setFormatter(LogFormatter logFormatter) {

    }
}
