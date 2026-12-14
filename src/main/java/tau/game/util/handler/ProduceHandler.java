package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;
import tau.game.units.UnitType;
import tau.game.util.command.CreateUnitCommand;
import tau.game.util.command.ProduceUnitCommand;

import java.time.LocalDateTime;
import java.util.Arrays;

public class ProduceHandler extends Handler {
    public ProduceHandler(GameFacade facade, Logger logger) {
        super(facade, logger);
    }

    //produce <unitType> at <x>,<y>
    @Override
    public void handle(String[] input) {
        if (input[0].equals("produce")) {
            if (input.length != 4) {
                System.out.println("Produce command doesn't have enough arguments");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "Produce Command doesn't have enough arguments, current length=" + input.length));
                return;
            }

            UnitType type;
            int x, y;

            switch (input[1]) {
                case "swordsman" -> {
                    type = UnitType.SWORDSMAN;
                }
                case "ironclad" -> {
                    type = UnitType.IRONCLAD;
                }
                case "crossbowman" -> {
                    type = UnitType.CROSSBOWMAN;
                }
                case "scout" -> {
                    type = UnitType.SCOUT;
                }
                case "chariot" -> {
                    type = UnitType.CHARIOT;
                }
                case "horseman" -> {
                    type = UnitType.HORSEMAN;
                }
                default -> {
                    System.out.println("Invalid unitType");
                    logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                            "Produce Command has Invalid unitType=" + input[1]));
                    return;
                }
            }

            if (!input[2].equals("at")) {
                System.out.println("Typo in \"at\"");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "Produce Command has invalid arg=" + input[2]));
                return;
            }

            String[] position = input[3].split(",");

            try {
                x = Integer.parseInt(position[0]);
                y = Integer.parseInt(position[1]);
            }
            catch (Exception e) {
                System.out.println("Invalid x, y values");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "Invalid x, y values in Produce Command. CurrentTokens=" + Arrays.toString(position)));
                return;
            }

            System.out.println("Produce command is parsed.");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                    "Produce command is parsed; args: type=" + type + ", x=" + x + ", y=" + y));

            ProduceUnitCommand produceUnitCommand = new ProduceUnitCommand(facade, type, x, y);
            produceUnitCommand.execute();

            return;
        }

        next.handle(input);
    }
}
