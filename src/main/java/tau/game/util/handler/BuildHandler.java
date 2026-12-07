package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.attribute.Direction;
import tau.game.field.buildings.BuildingType;
import tau.game.util.command.BuildBuildingCommand;
import tau.game.util.command.MoveUnitCommand;

public class BuildHandler extends Handler {
    public BuildHandler(GameFacade facade) {
        super(facade);
    }

    //build <buildingType> at <x>,<y>
    @Override
    public void handle(String[] input) {
        if (input[0].equals("build")) {
            if (input.length != 4) {
                System.out.println("BuildCommand doesn't have enough arguments");
                return;
            }

            BuildingType type;

            switch (input[1]) {
                case "barracks" -> {
                    type = BuildingType.BARRACKS;
                }
                case "trainingCamp" -> {
                    type = BuildingType.TRAINING_CAMP;
                }
                default -> {
                    System.out.println("Invalid <buildingType> argument");
                    return;
                }
            }

            if (!input[2].equals("at")) {
                System.out.println("Invalid <at> argument");
                return;
            }

            int x, y;

            String[] position = input[3].split(",");

            try {
                x = Integer.parseInt(position[0]);
                y = Integer.parseInt(position[1]);
            }
            catch (Exception e) {
                System.out.println("Invalid x, y values");
                return;
            }

            System.out.println("Build command is parsed.");
            BuildBuildingCommand buildBuildingCommand = new BuildBuildingCommand(facade, type, x, y);
            buildBuildingCommand.execute();

            return;
        }

        next.handle(input);
    }
}
