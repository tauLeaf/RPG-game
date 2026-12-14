package tau.game.logger.formatter;

import tau.game.logger.LogEvent;

public class TextFormatter implements LogFormatter {
    @Override
    public String format(LogEvent logEvent) {
        String info = "[" + logEvent.getCurrentTimestamp() + "] [" + logEvent.getLogLevel() +
                "] [" + logEvent.getSource() + "] " + logEvent.getMessage();

        return info.replace("T", " ");
    }
}
