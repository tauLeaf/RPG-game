package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;
import tau.game.util.command.StatsCommand;

import java.time.LocalDateTime;

public class StatsHandler extends Handler {
    public StatsHandler(GameFacade facade, Logger logger) {
        super(facade, logger);
    }

    /*
    stats
    stats units
    stats buildings
    stats resources
     */
    @Override
    public void handle(String[] input) {
        if (input[0].equals("stats")) {
            StatsCommand statsCommand;

            if (input.length == 1) {
                statsCommand = new StatsCommand(facade, false, false, false);
            }
            else if (input.length == 2) {
                switch (input[1]) {
                    case "units" -> {
                        statsCommand = new StatsCommand(facade, true, false, false);
                    }
                    case "buildings" -> {
                        statsCommand = new StatsCommand(facade, false, true, false);
                    }
                    case "resources" -> {
                        statsCommand = new StatsCommand(facade, false, false, true);
                    }
                    default -> {
                        System.out.println("Invalid argument");
                        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                                "Stats Command has invalid arg=" + input[1]));
                        return;
                    }
                }
            }
            else {
                System.out.println("Invalid arguments");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "Stats Command has invalid args"));
                return;
            }

            System.out.println("Stats command is parsed.");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                    "Stats command is parsed; args=0"));

            statsCommand.execute();

            return;
        }

        System.out.println("Command is not defined");
        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                "Command is not defined. Handlers have finished process."));
    }
}
