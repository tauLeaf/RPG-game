package tau.game.util.command;

import tau.game.GameFacade;

public class SetFormatterCommand implements Command {
    private String loggerType;
    private GameFacade facade;

    public SetFormatterCommand(GameFacade facade, String loggerType) {
        this.facade = facade;
        this.loggerType = loggerType;
    }

    @Override
    public void execute() {
        facade.setFormatter(loggerType);
    }
}
