package tau.game.logger;

import java.time.LocalDateTime;

public class LogEvent {
    private LocalDateTime timestamp;
    private LogLevelType level;
    private LogSourceType source;
    private String message;

    public LogEvent(LocalDateTime timestamp, LogLevelType level, LogSourceType source, String message) {
        this.timestamp = timestamp;
        this.level = level;
        this.source = source;
        this.message = message;
    }
}
