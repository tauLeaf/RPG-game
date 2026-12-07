package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.attribute.Direction;
import tau.game.util.command.CollectResourceCommand;
import tau.game.util.command.MoveUnitCommand;

public class CollectHandler extends Handler {
    public CollectHandler(GameFacade facade) {
        super(facade);
    }

    //collect unit <id> from <x>,<y>
    @Override
    public void handle(String[] input) {
        if (input[0].equals("collect")) {
            if (input.length != 5) {
                System.out.println("Collect Command doesn't have enough arguments");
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

            if (!input[3].equals("from")) {
                System.out.println("Invalid " + input[3] + " argument");
                return;
            }

            int x, y;

            String[] position = input[4].split(",");

            try {
                x = Integer.parseInt(position[0]);
                y = Integer.parseInt(position[1]);
            }
            catch (Exception e) {
                System.out.println("Invalid x, y values");
                return;
            }

            System.out.println("Collect command is parsed.");
            CollectResourceCommand collectResourceCommand = new CollectResourceCommand(facade, id, x, y);
            collectResourceCommand.execute();

            return;
        }

        next.handle(input);
    }
}
