package tau.game.util.command;

import tau.game.GameFacade;
import tau.game.attribute.Direction;

public class MoveUnitCommand implements Command {
    private GameFacade facade;
    private int id;
    private Direction direction;

    public MoveUnitCommand(GameFacade facade, int id, Direction direction) {
        this.facade = facade;
        this.id = id;
        this.direction = direction;
    }

    @Override
    public void execute() {
        facade.moveUnit(id, direction);
    }
}
