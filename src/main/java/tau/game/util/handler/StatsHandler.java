package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.util.command.StatsCommand;

public class StatsHandler extends Handler {
    public StatsHandler(GameFacade facade) {
        super(facade);
    }

    /*
    stats
    stats units
    stats buildings
    stats resources
     */
    @Override
    public void handle(String[] input) {
        if (input[0].equals("stats")) {
            StatsCommand statsCommand;

            if (input.length == 1) {
                statsCommand = new StatsCommand(facade, false, false, false);
            }
            else if (input.length == 2) {
                switch (input[1]) {
                    case "units" -> {
                        statsCommand = new StatsCommand(facade, true, false, false);
                    }
                    case "buildings" -> {
                        statsCommand = new StatsCommand(facade, false, true, false);
                    }
                    case "resources" -> {
                        statsCommand = new StatsCommand(facade, false, false, true);
                    }
                    default -> {
                        System.out.println("Invalid argument");
                        return;
                    }
                }
            }
            else {
                System.out.println("Invalid arguments");
                return;
            }

            System.out.println("Stats command is parsed.");
            statsCommand.execute();

            return;
        }

        System.out.println("Command is not defined");
    }
}
