package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;
import tau.game.units.UnitType;
import tau.game.util.command.CreateUnitCommand;
import tau.game.util.command.ResearchCommand;

import java.time.LocalDateTime;

public class ResearchHandler extends Handler {
    public ResearchHandler(GameFacade facade, Logger logger) {
        super(facade, logger);
    }

    //research
    @Override
    public void handle(String[] input) {
        if (input[0].equals("research")) {
            if (input.length != 1) {
                System.out.println("Research command doesn't have enough arguments");
                logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                        "Research Command doesn't have enough arguments, current length=" + input.length));
                return;
            }

            System.out.println("Research command is parsed.");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                    "Produce command is parsed. Args=0"));

            ResearchCommand researchCommand = new ResearchCommand(facade);
            researchCommand.execute();

            return;
        }

        next.handle(input);
    }
}
