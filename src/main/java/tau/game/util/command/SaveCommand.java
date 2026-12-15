package tau.game.util.command;

import com.fasterxml.jackson.core.JsonProcessingException;
import tau.game.GameFacade;

public class SaveCommand implements Command {
    private GameFacade facade;
    private String fileName;

    public SaveCommand(GameFacade facade, String fileName) {
        this.facade = facade;
        this.fileName = fileName;
    }

    @Override
    public void execute() throws JsonProcessingException {
        facade.save(fileName);
    }
}
