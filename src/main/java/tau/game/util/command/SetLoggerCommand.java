package tau.game.util.command;

import tau.game.GameFacade;
import tau.game.units.UnitType;

public class SetLoggerCommand implements Command {
    private String loggerType;
    private String fileName;
    private GameFacade facade;

    public SetLoggerCommand(GameFacade facade, String loggerType, String fileName) {
        this.facade = facade;
        this.loggerType = loggerType;
        this.fileName = fileName;
    }

    @Override
    public void execute() {
        facade.setLogger(loggerType, fileName);
    }
}
