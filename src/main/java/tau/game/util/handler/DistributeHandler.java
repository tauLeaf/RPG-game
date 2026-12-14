package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;
import tau.game.util.command.DistributeResourcesCommand;
import tau.game.util.command.HealCommand;

import java.time.LocalDateTime;

public class DistributeHandler extends Handler {
    public DistributeHandler(GameFacade facade, Logger logger) {
        super(facade, logger);
    }

    //distribute <act> <amount>
    @Override
    public void handle(String[] input) {
        if (input[0].equals("distribute")) {
            if (input.length != 3) {
                System.out.println("Distribute command doesn't have enough arguments");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "Distribute Command doesn't have enough arguments, current length=" + input.length));
                return;
            }

            String act;

            if (!input[1].equals("put") && !input[1].equals("pull")) {
                System.out.println("Invalid argument: " + input[1]);
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "Distribute Command has Invalid argument: " + input[1]));
                return;
            }
            act = input[1];

            int amount;

            try {
                amount = Integer.parseInt(input[2]);
            }
            catch (Exception e) {
                System.out.println("Invalid \"amount\" value");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "Distribute Command has Invalid argument: " + input[2]));
                return;
            }

            System.out.println("Distribute command is parsed.");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                    "Distribute command is parsed; args: act=" + act + ", amount=" + amount));

            DistributeResourcesCommand distributeResourcesCommand = new DistributeResourcesCommand(facade, act, amount);
            distributeResourcesCommand.execute();

            return;
        }

        next.handle(input);
    }
}
