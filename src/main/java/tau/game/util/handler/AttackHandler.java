package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.util.command.AttackCommand;

public class AttackHandler extends Handler {
    public AttackHandler(GameFacade facade) {
        super(facade);
    }

    //attack unit <id> target <id>
    @Override
    public void handle(String[] input) {
        if (input[0].equals("attack")) {
            if (input.length != 5) {
                System.out.println("AttackCommand doesn't have enough arguments");
                return;
            }

            if (!input[1].equals("unit")) {
                System.out.println("Invalid " + input[1] + " argument");
                return;
            }

            int unitId, targetId;

            try {
                unitId = Integer.parseInt(input[2]);
            }
            catch (Exception e) {
                System.out.println("Invalid \"unitId\" value");
                return;
            }

            if (!input[3].equals("target")) {
                System.out.println("Invalid " + input[3] + " argument");
                return;
            }

            try {
                targetId = Integer.parseInt(input[4]);
            }
            catch (Exception e) {
                System.out.println("Invalid \"targetId\" value");
                return;
            }
            System.out.println("Attack command is parsed.");
            AttackCommand attackCommand = new AttackCommand(facade, unitId, targetId);
            attackCommand.execute();

            return;
        }

        next.handle(input);
    }
}
