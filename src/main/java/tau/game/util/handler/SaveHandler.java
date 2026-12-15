package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;
import tau.game.units.UnitType;
import tau.game.util.command.CreateUnitCommand;
import tau.game.util.command.SaveCommand;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Arrays;

public class SaveHandler extends Handler {
    public SaveHandler(GameFacade facade, Logger logger) {
        super(facade, logger);
    }
    //save <fileName>

    @Override
    public void handle(String[] input) throws IOException {
        if (input[0].equals("save")) {
            if (input.length != 2) {
                System.out.println("SaveCommand doesn't have enough arguments");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "SaveCommand doesn't have enough arguments, current length=" + input.length));
                return;
            }

            String fileName = input[1];

            SaveCommand saveCommand = new SaveCommand(facade, fileName);
            saveCommand.execute();

            return;
        }

        next.handle(input);
    }
}
