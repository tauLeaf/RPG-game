package tau.game.util.command;

import tau.game.GameFacade;
import tau.game.field.buildings.BuildingType;

public class CollectResourceCommand implements Command {
    private GameFacade facade;
    private int unitId;
    private int x;
    private int y;

    public CollectResourceCommand(GameFacade facade, int unitId, int x, int y) {
        this.facade = facade;
        this.unitId = unitId;
        this.x = x;
        this.y = y;
    }

    @Override
    public void execute() {
        facade.collectResource(unitId, x, y);
    }
}
