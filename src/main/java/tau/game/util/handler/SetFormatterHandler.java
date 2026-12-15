package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;
import tau.game.util.command.SetFormatterCommand;
import tau.game.util.command.SetLoggerCommand;

import java.io.IOException;
import java.time.LocalDateTime;

public class SetFormatterHandler extends Handler {
    public SetFormatterHandler(GameFacade facade, Logger logger) {
        super(facade, logger);
    }
    //set_format <formatType>

    @Override
    public void handle(String[] input) throws IOException {
        if (input[0].equals("set_format")) {
            if (input.length != 2) {
                System.out.println("SetFormatterCommand doesn't have enough arguments");
                return;
            }

            String formatType = null;

            switch (input[1]) {
                case "text", "json", "csv" -> {
                    formatType = input[1];
                }
                default -> {
                    System.out.println("Invalid loggerType");
                    return;
                }
            }

            SetFormatterCommand setFormatterCommand = new SetFormatterCommand(facade, formatType);
            setFormatterCommand.execute();

            return;
        }

        next.handle(input);
    }
}
