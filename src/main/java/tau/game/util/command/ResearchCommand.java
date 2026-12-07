package tau.game.util.command;

import tau.game.GameFacade;

public class ResearchCommand implements Command {
    private GameFacade facade;

    public ResearchCommand(GameFacade facade) {
        this.facade = facade;
    }

    @Override
    public void execute() {
        facade.research();
    }
}
