package tau.game.util.command;

import com.fasterxml.jackson.core.JsonProcessingException;

import java.io.IOException;

public interface Command {
    void execute() throws IOException;
}
