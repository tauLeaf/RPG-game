package tau.game.logger;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class LogEvent {
    private LocalDateTime timestamp;
    private LogLevelType level;
    private LogSourceType source;
    private String message;
    private String formattedMessage;

    public LogEvent(LocalDateTime timestamp, LogLevelType level, LogSourceType source, String message) {
        this.timestamp = timestamp;
        this.level = level;
        this.source = source;
        this.message = message;
    }

    public LocalDateTime getCurrentTimestamp() {
        // cut nanoseconds
        return timestamp.truncatedTo(ChronoUnit.SECONDS);
    }

    public LogLevelType getLogLevel() {
        return level;
    }

    public LogSourceType getSource() {
        return source;
    }

    public String getMessage() {
        return message;
    }

    public String getFormattedMessage() {
        return formattedMessage;
    }

    public void setFormattedMessage(String formattedMessage) {
        this.formattedMessage = formattedMessage;
    }
}
