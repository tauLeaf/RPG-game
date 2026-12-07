package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.util.command.DistributeResourcesCommand;
import tau.game.util.command.HealCommand;

public class DistributeHandler extends Handler {
    public DistributeHandler(GameFacade facade) {
        super(facade);
    }

    //distribute <act> <amount>
    @Override
    public void handle(String[] input) {
        if (input[0].equals("distribute")) {
            if (input.length != 3) {
                System.out.println("Distribute command doesn't have enough arguments");
                return;
            }

            String act;

            if (!input[1].equals("put") && !input[1].equals("pull")) {
                System.out.println("Invalid " + input[1] + " argument");
                return;
            }
            act = input[1];

            int amount;

            try {
                amount = Integer.parseInt(input[2]);
            }
            catch (Exception e) {
                System.out.println("Invalid \"amount\" value");
                return;
            }

            System.out.println("Distribute command is parsed.");
            DistributeResourcesCommand distributeResourcesCommand = new DistributeResourcesCommand(facade, act, amount);
            distributeResourcesCommand.execute();

            return;
        }

        next.handle(input);
    }
}
