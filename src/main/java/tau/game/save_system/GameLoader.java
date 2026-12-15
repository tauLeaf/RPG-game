package tau.game.save_system;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;

public class GameLoader {
    public static GameMemento load(String fileName, Logger logger) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);

        if (!FileValidator.validate(fileName)) {
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.ERROR, LogSourceType.LOAD,
                    "Invalid Validate: validate process finished with false"));
            throw new IOException("Invalid Validate");
        }

        /*
        файл гарантированно закрывается после завершения операции, в том числе если во время записи возникает
        исключение ввода-вывода.
        Jackson самостоятельно открывает и закрывает поток, когда ему передан объект File.
        */
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String signature = reader.readLine();
            int version = Integer.parseInt(reader.readLine());
            long checksum = Long.parseLong(reader.readLine());

            StringBuilder json = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                json.append(line);
            }

            GameMemento memento = mapper.readValue(json.toString(), GameMemento.class);
            memento.setChecksum(checksum);
            memento.setVersion(version);

            return memento;

        } catch (IOException e) {
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.ERROR, LogSourceType.LOAD,
                    "Load error: loading process interrupted"));
            throw new RuntimeException("Load error", e);
        }
    }
}
