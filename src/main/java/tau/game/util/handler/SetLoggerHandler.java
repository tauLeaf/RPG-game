package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.logger.*;
import tau.game.units.UnitType;
import tau.game.util.command.CreateUnitCommand;
import tau.game.util.command.SetLoggerCommand;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Arrays;

public class SetLoggerHandler extends Handler {
    public SetLoggerHandler(GameFacade facade, Logger logger) {
        super(facade, logger);
    }
    //set_logger <loggerType> <fileName>

    @Override
    public void handle(String[] input) throws IOException {
        if (input[0].equals("set_logger")) {
            if (input.length != 2 && input.length != 3) {
                System.out.println("SetLoggerCommand doesn't have enough arguments");
                return;
            }

            String loggerType, fileName = null;

            switch (input[1]) {
                case "console", "file", "null" -> {
                    loggerType = input[1];
                }
                default -> {
                    System.out.println("Invalid loggerType");
                    return;
                }
            }

            if (input.length == 3) {
                fileName = input[2];
            }

            SetLoggerCommand setLoggerCommand = new SetLoggerCommand(facade, loggerType, fileName);
            setLoggerCommand.execute();

            return;
        }

        next.handle(input);
    }
}
