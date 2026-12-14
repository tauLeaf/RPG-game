package tau.game.logger.formatter;

import tau.game.logger.LogEvent;

public class CsvFormatter implements LogFormatter {
    @Override
    public String format(LogEvent logEvent) {
        String message = escapeCsv(logEvent.getMessage());
        String info = logEvent.getCurrentTimestamp() + ";"
                + logEvent.getLogLevel() + ";"
                + logEvent.getSource() + ";"
                + message;

        return info.replace("T", " ");
    }

    private String escapeCsv(String text) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            switch (c) {
                case ';':
                    result.append(" ");
                    break;

                case '\n':
                    result.append(" ");
                    break;

                default:
                    result.append(c);
            }
        }

        return result.toString();
    }
}
