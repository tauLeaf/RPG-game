package tau.game.util.command;

import tau.game.GameFacade;
import tau.game.field.buildings.BuildingType;

public class BuildBuildingCommand implements Command {
    private GameFacade facade;
    private BuildingType type;
    private int x;
    private int y;

    public BuildBuildingCommand(GameFacade facade, BuildingType type, int x, int y) {
        this.facade = facade;
        this.type = type;
        this.x = x;
        this.y = y;
    }

    @Override
    public void execute() {
        facade.buildBuilding(type, x, y);
    }
}
