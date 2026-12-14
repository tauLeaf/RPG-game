package tau.game.logger.formatter;

public class FormatterFactory {
    public LogFormatter createFormatter(String formatterType) {
        return switch (formatterType) {
            case "text" -> new TextFormatter();
            case "json" -> new JsonFormatter();
            case "csv" -> new CsvFormatter();
            default -> throw new IllegalArgumentException("Invalid formatterType in createFormatter");
        };
    }
}
