package tau.game.logger;

import tau.game.logger.formatter.CsvFormatter;
import tau.game.logger.formatter.JsonFormatter;
import tau.game.logger.formatter.LogFormatter;
import tau.game.logger.formatter.TextFormatter;

public class LoggingProxy implements Logger {
    private Logger currentLogger;
    private LogFormatter logFormatter;

    @Override
    public void log(LogEvent logEvent) {
        logEvent.setFormattedMessage(logFormatter.format(logEvent));
        currentLogger.log(logEvent);
    }

    @Override
    public void setFormatter(LogFormatter logFormatter) {
        this.logFormatter = logFormatter;
    }

    public void setLogger(Logger newLogger) {
        currentLogger = newLogger;
    }

    public void setLoggerFromString(String loggerType, String fileName) {
        switch (loggerType) {
            case "console" -> {
                currentLogger = new ConsoleLogger();
            }
            case "file" -> {
                currentLogger = new FileLogger(fileName);
            }
            case "null" -> {
                currentLogger = new NullLogger();
            }
            default -> {
                throw new IllegalArgumentException("Invalid loggerType in setLoggerFromString");
            }
        }
    }

    public void setFormatterFromString(String formatterType) {
        switch (formatterType) {
            case "text" -> {
                logFormatter = new TextFormatter();
            }
            case "json" -> {
                logFormatter = new JsonFormatter();
            }
            case "csv" -> {
                logFormatter = new CsvFormatter();
            }
            default -> {
                throw new IllegalArgumentException("Invalid logFormatter in setFormatterFromString");
            }
        }
    }
}