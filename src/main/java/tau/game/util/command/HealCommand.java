package tau.game.util.command;

import tau.game.GameFacade;

public class HealCommand implements Command {
    private GameFacade facade;
    private int unitId;

    public HealCommand(GameFacade facade, int unitId) {
        this.facade = facade;
        this.unitId = unitId;
    }

    @Override
    public void execute() {
        facade.heal(unitId);
    }
}
