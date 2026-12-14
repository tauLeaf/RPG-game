package tau.game.logger.formatter;

import tau.game.logger.LogEvent;

public class JsonFormatter implements LogFormatter {
    @Override
    public String format(LogEvent logEvent) {
        String message = escapeJson(logEvent.getMessage());

        return "{\"timestamp\": \"" + logEvent.getCurrentTimestamp() + "\", " +
                "\"level\": \"" + logEvent.getLogLevel() + "\", " +
                "\"source\": \"" + logEvent.getSource() + "\", " +
                "\"message\": \"" + message + "\"}";
    }

    private String escapeJson(String text) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            switch (c) {
                case '"':
                    result.append("\\\"");
                    break;

                case '\\':
                    result.append("\\\\");
                    break;

                case '\n':
                    result.append("\\n");
                    break;

                case '\r':
                    result.append("\\r");
                    break;

                case '\t':
                    result.append("\\t");
                    break;

                case '\b':
                    result.append("\\b");
                    break;

                case '\f':
                    result.append("\\f");
                    break;

                default:
                    if (c < 0x20) {
                        result.append(String.format("\\u%04x", (int) c));
                    } else {
                        result.append(c);
                    }
            }
        }

        return result.toString();
    }
}
