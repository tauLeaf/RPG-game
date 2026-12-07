package tau.game.util.command;

import tau.game.GameFacade;

public class AttackCommand implements Command {
    private GameFacade facade;
    private int unitId;
    private int targetId;

    public AttackCommand(GameFacade facade, int unitId, int targetId) {
        this.facade = facade;
        this.unitId = unitId;
        this.targetId = targetId;
    }

    @Override
    public void execute() {
        facade.attack(unitId, targetId);
    }
}
