package tau.game.util.command;

import tau.game.GameFacade;

public class HelpCommand implements Command {
    private GameFacade facade;

    public HelpCommand(GameFacade facade) {
        this.facade = facade;
    }

    @Override
    public void execute() {
        System.out.println("Commands:");
        CommandInfo.printCreateCommandInfo();
        CommandInfo.printAttackCommandInfo();
        CommandInfo.printBuildBuildingCommandInfo();
        CommandInfo.printCollectCommantInfo();
        CommandInfo.printHealCommandInfo();
        CommandInfo.printMoveCommandInfo();
        CommandInfo.printProduceCommandInfo();
        CommandInfo.printResearchCommandInfo();
        CommandInfo.printHelpCommandInfo();
        CommandInfo.printDistributeCommandInfo();
        CommandInfo.printStatsCommandInfo();
    }
}
