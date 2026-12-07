package tau.game.util.command;

import tau.game.GameFacade;
import tau.game.units.UnitType;

public class CreateUnitCommand implements Command {
    private int x;
    private int y;
    private UnitType type;
    private GameFacade facade;

    public CreateUnitCommand(GameFacade facade, UnitType type, int x, int y) {
        this.facade = facade;
        this.type = type;
        this.x = x;
        this.y = y;
    }

    @Override
    public void execute() {
        facade.createFreeUnit(type, x, y);
    }
}
