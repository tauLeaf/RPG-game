package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.attribute.Direction;
import tau.game.field.buildings.BuildingType;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;
import tau.game.util.command.BuildBuildingCommand;
import tau.game.util.command.MoveUnitCommand;

import java.time.LocalDateTime;
import java.util.Arrays;

public class BuildHandler extends Handler {
    public BuildHandler(GameFacade facade, Logger logger) {
        super(facade, logger);
    }

    //build <buildingType> at <x>,<y>
    @Override
    public void handle(String[] input) {
        if (input[0].equals("build")) {
            if (input.length != 4) {
                System.out.println("BuildCommand doesn't have enough arguments");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "BuildCommand doesn't have enough arguments, current length=" + input.length));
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
                    System.out.println("Invalid argument: " + input[1]);
                    logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                            "BuildCommand has Invalid argument: " + input[1]));
                    return;
                }
            }

            if (!input[2].equals("at")) {
                System.out.println("Invalid argument: " + input[2]);
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "BuildCommand has Invalid argument: " + input[2]));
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
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "Invalid x, y values in BuildCommand. CurrentTokens=" + Arrays.toString(position)));
                return;
            }

            System.out.println("Build command is parsed.");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                    "BuildBuildingCommand command is parsed. Arguments: type=" + type + ", x=" + x + ", y=" + y));

            BuildBuildingCommand buildBuildingCommand = new BuildBuildingCommand(facade, type, x, y);
            buildBuildingCommand.execute();

            return;
        }

        next.handle(input);
    }
}
