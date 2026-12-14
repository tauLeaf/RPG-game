package tau.game.logger;

import tau.game.logger.formatter.LogFormatter;

public class ConsoleLogger implements Logger {
    @Override
    public void log(LogEvent logEvent) {
        System.out.println("[" + logEvent.getCurrentTimestamp() + "] [" + logEvent.getLogLevel() +
                "] [" + logEvent.getSource() + "] " + logEvent.getMessage());
    }

    @Override
    public void setFormatter(LogFormatter logFormatter) {

    }
}
