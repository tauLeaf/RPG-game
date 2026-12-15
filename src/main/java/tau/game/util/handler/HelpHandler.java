package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;
import tau.game.util.command.HelpCommand;

import java.io.IOException;
import java.time.LocalDateTime;

public class HelpHandler extends Handler {
    public HelpHandler(GameFacade facade, Logger logger) {
        super(facade, logger);
    }

    //help
    @Override
    public void handle(String[] input) throws IOException {
        if (input[0].equals("help")) {
            HelpCommand helpCommand = new HelpCommand(facade);
            helpCommand.execute();

            return;
        }

        next.handle(input);
    }
}
