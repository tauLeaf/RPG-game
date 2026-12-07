package tau.game.util.command;

import tau.game.GameFacade;

public class DistributeResourcesCommand implements Command {
    private GameFacade facade;
    private String act;
    private int amount;

    public DistributeResourcesCommand(GameFacade facade, String act, int amount) {
        this.facade = facade;
        this.act = act;
        this.amount = amount;
    }

    @Override
    public void execute() {
        facade.distributeResource(act, amount);
    }
}
