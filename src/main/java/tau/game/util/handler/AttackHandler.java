package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;
import tau.game.util.command.AttackCommand;

import java.time.LocalDateTime;

public class AttackHandler extends Handler {
    public AttackHandler(GameFacade facade, Logger logger) {
        super(facade, logger);
    }

    //attack unit <id> target <id>
    @Override
    public void handle(String[] input) {
        if (input[0].equals("attack")) {
            if (input.length != 5) {
                System.out.println("AttackCommand doesn't have enough arguments");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "AttackCommand doesn't have enough arguments, current length=" + input.length));
                return;
            }

            if (!input[1].equals("unit")) {
                System.out.println("Invalid " + input[1] + " argument");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "AttackCommand has invalid argument: " + input[1]));
                return;
            }

            int unitId, targetId;

            try {
                unitId = Integer.parseInt(input[2]);
            }
            catch (Exception e) {
                System.out.println("Invalid \"unitId\" value");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "Invalid \"unitId\" value: currentToken=" + input[2]));
                return;
            }

            if (!input[3].equals("target")) {
                System.out.println("Invalid " + input[3] + " argument");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "AttackCommand has Invalid " + input[3] + " argument."));
                return;
            }

            try {
                targetId = Integer.parseInt(input[4]);
            }
            catch (Exception e) {
                System.out.println("Invalid " + input[4] + " value");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "AttackCommand has Invalid " + input[4] + " argument."));
                return;
            }
            System.out.println("Attack command is parsed.");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                    "Attack command is parsed. args: unitId=" + unitId + ", targetId=" + targetId));

            AttackCommand attackCommand = new AttackCommand(facade, unitId, targetId);
            attackCommand.execute();

            return;
        }

        next.handle(input);
    }
}
