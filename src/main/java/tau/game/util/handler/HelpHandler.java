package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;
import tau.game.util.command.HelpCommand;

import java.time.LocalDateTime;

public class HelpHandler extends Handler {
    public HelpHandler(GameFacade facade, Logger logger) {
        super(facade, logger);
    }

    //help
    @Override
    public void handle(String[] input) {
        if (input[0].equals("help")) {

            System.out.println("Help command is parsed.");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                    "Help command is parsed; args=0"));

            HelpCommand helpCommand = new HelpCommand(facade);
            helpCommand.execute();

            return;
        }

        next.handle(input);
    }
}
