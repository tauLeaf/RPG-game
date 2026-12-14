package tau.game.logger;

import tau.game.logger.formatter.LogFormatter;

public class ConsoleLogger implements Logger {
    private LogFormatter logFormatter;

    @Override
    public void log(LogEvent logEvent) {
        System.out.println(logEvent.getFormattedMessage());
    }

    @Override
    public void setFormatter(LogFormatter logFormatter) {
        this.logFormatter = logFormatter;
    }
}
