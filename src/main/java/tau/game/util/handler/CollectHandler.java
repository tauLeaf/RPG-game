package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.attribute.Direction;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;
import tau.game.util.command.CollectResourceCommand;
import tau.game.util.command.MoveUnitCommand;

import java.time.LocalDateTime;
import java.util.Arrays;

public class CollectHandler extends Handler {
    public CollectHandler(GameFacade facade, Logger logger) {
        super(facade, logger);
    }

    //collect unit <id> from <x>,<y>
    @Override
    public void handle(String[] input) {
        if (input[0].equals("collect")) {
            if (input.length != 5) {
                System.out.println("Collect Command doesn't have enough arguments");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "Collect doesn't have enough arguments, current length=" + input.length));
                return;
            }

            if (!input[1].equals("unit")) {
                System.out.println("Invalid argument: " + input[1]);
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "Collect has Invalid argument: " + input[1]));
                return;
            }

            int id;

            try {
                id = Integer.parseInt(input[2]);
            }
            catch (Exception e) {
                System.out.println("Invalid \"id\" value");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "Collect has Invalid argument: " + input[2]));
                return;
            }

            if (!input[3].equals("from")) {
                System.out.println("Invalid " + input[3] + " argument");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "Collect has Invalid argument: " + input[3]));
                return;
            }

            int x, y;

            String[] position = input[4].split(",");

            try {
                x = Integer.parseInt(position[0]);
                y = Integer.parseInt(position[1]);
            }
            catch (Exception e) {
                System.out.println("Invalid x, y values");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "Invalid x, y values in CollectCommand. CurrentTokens=" + Arrays.toString(position)));
                return;
            }

            System.out.println("Collect command is parsed.");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                    "Collect command is parsed; args: id=" + id + ", x=" + x + ", y=" + y));

            CollectResourceCommand collectResourceCommand = new CollectResourceCommand(facade, id, x, y);
            collectResourceCommand.execute();

            return;
        }

        next.handle(input);
    }
}
