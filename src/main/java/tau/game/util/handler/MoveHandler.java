package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.attribute.Direction;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;
import tau.game.util.command.MoveUnitCommand;

import java.io.IOException;
import java.time.LocalDateTime;

public class MoveHandler extends Handler {
    public MoveHandler(GameFacade facade, Logger logger) {
        super(facade, logger);
    }

    //move unit <id> to <direction>
    @Override
    public void handle(String[] input) throws IOException {
        if (input[0].equals("move")) {
            if (input.length != 5) {
                System.out.println("MoveCommand doesn't have enough arguments");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "MoveCommand doesn't have enough arguments, current length=" + input.length));
                return;
            }

            if (!input[1].equals("unit")) {
                System.out.println("Invalid argument: " + input[1]);
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "MoveCommand has Invalid argument: " + input[1]));
                return;
            }

            int id;
            Direction direction;

            try {
                id = Integer.parseInt(input[2]);
            }
            catch (Exception e) {
                System.out.println("Invalid \"id\" value");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "MoveCommand has Invalid argument: " + input[2]));
                return;
            }

            if (!input[3].equals("to")) {
                System.out.println("Invalid " + input[3] + " argument");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "MoveCommand has Invalid argument: " + input[3]));
                return;
            }

            switch (input[4]) {
                case "up" -> {
                    direction = Direction.UP;
                }
                case "down" -> {
                    direction = Direction.DOWN;
                }
                case "left" -> {
                    direction = Direction.LEFT;
                }
                case "right" -> {
                    direction = Direction.RIGHT;
                }
                default -> {
                    System.out.println("Invalid " + input[4] + " argument");
                    logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                            "MoveCommand has Invalid argument: " + input[4]));
                    return;
                }
            }

            MoveUnitCommand moveUnitCommand = new MoveUnitCommand(facade, id, direction);
            moveUnitCommand.execute();

            return;
        }

        next.handle(input);
    }
}
