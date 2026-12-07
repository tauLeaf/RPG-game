package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.attribute.Direction;
import tau.game.util.command.MoveUnitCommand;

public class MoveHandler extends Handler {
    public MoveHandler(GameFacade facade) {
        super(facade);
    }

    //move unit <id> to <direction>
    @Override
    public void handle(String[] input) {
        if (input[0].equals("move")) {
            if (input.length != 5) {
                System.out.println("MoveCommand doesn't have enough arguments");
                return;
            }

            if (!input[1].equals("unit")) {
                System.out.println("Invalid " + input[1] + " argument");
                return;
            }

            int id;
            Direction direction;

            try {
                id = Integer.parseInt(input[2]);
            }
            catch (Exception e) {
                System.out.println("Invalid \"id\" value");
                return;
            }

            if (!input[3].equals("to")) {
                System.out.println("Invalid " + input[3] + " argument");
                return;
            }

            switch (input[4]) {
                case "up" -> {
                    direction = Direction.UP;
                }
                case "down" -> {
                    direction = Direction.DOWN;
                }
                case "left" -> {
                    direction = Direction.LEFT;
                }
                case "right" -> {
                    direction = Direction.RIGHT;
                }
                default -> {
                    System.out.println("Invalid " + input[4] + " argument");
                    return;
                }
            }

            System.out.println("Move command is parsed.");
            MoveUnitCommand moveUnitCommand = new MoveUnitCommand(facade, id, direction);
            moveUnitCommand.execute();

            return;
        }

        next.handle(input);
    }
}
