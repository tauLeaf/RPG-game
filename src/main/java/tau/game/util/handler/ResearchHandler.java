package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.units.UnitType;
import tau.game.util.command.CreateUnitCommand;
import tau.game.util.command.ResearchCommand;

public class ResearchHandler extends Handler {
    public ResearchHandler(GameFacade facade) {
        super(facade);
    }

    //research
    @Override
    public void handle(String[] input) {
        if (input[0].equals("research")) {
            if (input.length != 1) {
                System.out.println("Research command doesn't have enough arguments");
                return;
            }

            System.out.println("Research command is parsed.");
            ResearchCommand researchCommand = new ResearchCommand(facade);
            researchCommand.execute();

            return;
        }

        next.handle(input);
    }
}
