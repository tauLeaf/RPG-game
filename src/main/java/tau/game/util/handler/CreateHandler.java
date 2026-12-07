package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.units.UnitType;
import tau.game.util.command.CreateUnitCommand;

public class CreateHandler extends Handler {
    public CreateHandler(GameFacade facade) {
        super(facade);
    }
    //create <unitType> at <x>,<y>

    @Override
    public void handle(String[] input) {
        if (input[0].equals("create")) {
            if (input.length != 4) {
                System.out.println("CreateCommand doesn't have enough arguments");
                return;
            }

            UnitType type;
            int x, y;

            switch (input[1]) {
                case "swordsman" -> {
                    type = UnitType.SWORDSMAN;
                }
                case "ironclad" -> {
                    type = UnitType.IRONCLAD;
                }
                case "crossbowman" -> {
                    type = UnitType.CROSSBOWMAN;
                }
                case "scout" -> {
                    type = UnitType.SCOUT;
                }
                case "chariot" -> {
                    type = UnitType.CHARIOT;
                }
                case "horseman" -> {
                    type = UnitType.HORSEMAN;
                }
                default -> {
                    System.out.println("Unit type is not allowed");
                    return;
                }
            }

            if (!input[2].equals("at")) {
                System.out.println("Typo in \"at\"");
                return;
            }

            String[] position = input[3].split(",");

            try {
                x = Integer.parseInt(position[0]);
                y = Integer.parseInt(position[1]);
            }
            catch (Exception e) {
                System.out.println("Invalid x, y values");
                return;
            }

            System.out.println("Create command is parsed.");
            CreateUnitCommand createUnitCommand = new CreateUnitCommand(facade, type, x, y);
            createUnitCommand.execute();

            return;
        }

        next.handle(input);
    }
}
