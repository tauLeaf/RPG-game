package tau.game.util.command;

import tau.game.GameFacade;

public class StatsCommand implements Command {
    private GameFacade facade;
    private boolean isUnits;
    private boolean isBuildings;
    private boolean isResources;

    public StatsCommand(GameFacade facade, boolean isUnits, boolean isBuildings, boolean isResources) {
        this.facade = facade;
        this.isUnits = isUnits;
        this.isBuildings = isBuildings;
        this.isResources = isResources;
    }

    @Override
    public void execute() {
        if (!isUnits && !isBuildings && !isResources) {
            facade.getStats();
        }
        else if (isUnits) {
            facade.printUnitStats();
        }
        else if (isBuildings) {
            facade.printBuildingStats();
        }
        else if (isResources) {
            facade.printResourceStats();
        }
    }
}
