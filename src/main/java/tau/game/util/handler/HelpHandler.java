package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.util.command.HelpCommand;

public class HelpHandler extends Handler {
    public HelpHandler(GameFacade facade) {
        super(facade);
    }

    //help
    @Override
    public void handle(String[] input) {
        if (input[0].equals("help")) {

            System.out.println("Help command is parsed.");
            HelpCommand helpCommand = new HelpCommand(facade);
            helpCommand.execute();

            return;
        }

        next.handle(input);
    }
}
