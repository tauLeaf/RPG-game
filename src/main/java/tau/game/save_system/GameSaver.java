package tau.game.save_system;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.zip.CRC32;

public class GameSaver {
    public static void save(GameEngine engine, String fileName, Logger logger) throws JsonProcessingException {
        GameMemento memento = engine.createMemento();

        ObjectMapper mapper = new ObjectMapper();

        /*
        файл гарантированно закрывается после завершения операции, в том числе если во время записи возникает
        исключение ввода-вывода.
        Jackson самостоятельно открывает и закрывает поток, когда ему передан объект File.
        */
        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(fileName), StandardCharsets.UTF_8)) {
            writer.write("GAME_SAVE_V1");
            writer.newLine();

            writer.write(String.valueOf(memento.getVersion()));
            writer.newLine();

            String json = mapper.writeValueAsString(memento);
            System.out.println("calculateChecksum: " + calculateChecksum(json));
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.SAVE,
                    "calculateChecksum: " + calculateChecksum(json)));

            writer.write(String.valueOf(calculateChecksum(json)));
            writer.newLine();

            writer.write(json);

        } catch (IOException e) {
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.ERROR, LogSourceType.SAVE,
                    "Save operation aborted: the saving process interrupted"));
            throw new RuntimeException("Save operation aborted", e);
        }
    }

    public static long calculateChecksum(String json) {
        CRC32 crc32 = new CRC32();
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        crc32.update(bytes);
        return crc32.getValue();
    }
}
