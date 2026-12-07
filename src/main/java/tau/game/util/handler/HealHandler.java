package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.attribute.Direction;
import tau.game.util.command.HealCommand;
import tau.game.util.command.MoveUnitCommand;

public class HealHandler extends Handler {
    public HealHandler(GameFacade facade) {
        super(facade);
    }

    //heal unit <id>
    @Override
    public void handle(String[] input) {
        if (input[0].equals("heal")) {
            if (input.length != 3) {
                System.out.println("Heal command doesn't have enough arguments");
                return;
            }

            if (!input[1].equals("unit")) {
                System.out.println("Invalid " + input[1] + " argument");
                return;
            }

            int id;

            try {
                id = Integer.parseInt(input[2]);
            }
            catch (Exception e) {
                System.out.println("Invalid \"id\" value");
                return;
            }

            System.out.println("Heal command is parsed.");
            HealCommand healCommand = new HealCommand(facade, id);
            healCommand.execute();

            return;
        }

        next.handle(input);
    }
}
