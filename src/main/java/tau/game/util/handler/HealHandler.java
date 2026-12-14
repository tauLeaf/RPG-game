package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.attribute.Direction;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;
import tau.game.util.command.HealCommand;
import tau.game.util.command.MoveUnitCommand;

import java.time.LocalDateTime;

public class HealHandler extends Handler {
    public HealHandler(GameFacade facade, Logger logger) {
        super(facade, logger);
    }

    //heal unit <id>
    @Override
    public void handle(String[] input) {
        if (input[0].equals("heal")) {
            if (input.length != 3) {
                System.out.println("Heal command doesn't have enough arguments");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "Heal Command doesn't have enough arguments, current length=" + input.length));
                return;
            }

            if (!input[1].equals("unit")) {
                System.out.println("Invalid argument: " + input[1]);
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "Heal Command has Invalid argument: " + input[1]));
                return;
            }

            int id;

            try {
                id = Integer.parseInt(input[2]);
            }
            catch (Exception e) {
                System.out.println("Invalid \"id\" value");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "Heal Command has Invalid argument: " + input[2]));
                return;
            }

            System.out.println("Heal command is parsed.");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                    "Heal command is parsed; args: id=" + id));

            HealCommand healCommand = new HealCommand(facade, id);
            healCommand.execute();

            return;
        }

        next.handle(input);
    }
}
