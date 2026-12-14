package tau.game.logger;

import tau.game.logger.formatter.LogFormatter;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileLogger implements Logger {
    private LogFormatter logFormatter;
    private String fileName;

    public FileLogger(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void log(LogEvent logEvent) {
        String info = logEvent.getFormattedMessage();

        //TODO: optimize
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(info);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }
    }

    @Override
    public void setFormatter(LogFormatter logFormatter) {
        this.logFormatter = logFormatter;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
}