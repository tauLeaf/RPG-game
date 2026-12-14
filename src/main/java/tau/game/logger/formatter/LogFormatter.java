package tau.game.logger.formatter;

import tau.game.logger.LogEvent;

public interface LogFormatter {
    String format(LogEvent logEvent);
}
