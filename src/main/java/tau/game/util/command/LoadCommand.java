package tau.game.util.command;

import tau.game.GameFacade;

import java.io.IOException;

public class LoadCommand implements Command {
    private GameFacade facade;
    private String fileName;

    public LoadCommand(GameFacade facade, String fileName) {
        this.facade = facade;
        this.fileName = fileName;
    }

    @Override
    public void execute() throws IOException {
        facade.load(fileName);
    }
}
