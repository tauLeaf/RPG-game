package tau.game;

import tau.game.attribute.Direction;
import tau.game.field.buildings.BuildingType;
import tau.game.units.Unit;
import tau.game.units.UnitType;
import tau.game.util.GameFieldDraw;
import tau.game.util.command.HelpCommand;
import tau.game.util.handler.*;

public class GameFacade {
    private GameMediator mediator;

    public GameFacade(GameMediator mediator) {
        this.mediator = mediator;
    }

    public void processInput(String input) {
        String[] tokens = input.split(" ");

        if (tokens.length == 0) {
            System.out.println("Empty command");
            return;
        }

        Handler handler = new CreateHandler(this);
        handler.setNext(new AttackHandler(this))
                .setNext(new BuildHandler(this))
                .setNext(new CollectHandler(this))
                .setNext(new HealHandler(this))
                .setNext(new MoveHandler(this))
                .setNext(new ProduceHandler(this))
                .setNext(new ResearchHandler(this))
                .setNext(new HelpHandler(this))
                .setNext(new DistributeHandler(this))
                .setNext(new StatsHandler(this));

        handler.handle(tokens);
    }

    public void createFreeUnit(UnitType type, int x, int y) {
        mediator.createUnit(type, x, y);
    }

    public void produceUnit(UnitType type, int x, int y) {
        mediator.produceUnit(type, x, y);
    }

    public void moveUnit(int unitId, Direction direction) {
        mediator.moveUnit(unitId, direction);
    }

    public void attack(int unitId, int targetId) {
        mediator.attack(unitId, targetId);
    }

    public void collectResource(int unitId, int x, int y) {
        mediator.collectResource(unitId, x, y);
    }

    public void heal(int unitId) {
        mediator.heal(unitId);
    }

    public void buildBuilding(BuildingType type, int x, int y) {
        mediator.createBuilding(type, x, y);
    }

    public void research() {
        mediator.research();
    }

    public void distributeResource(String act, int amount) {
        mediator.distributeResource(act, amount);
    }

    public void getStats() {
        mediator.getStats();
    }

    public void printUnitStats() {
        mediator.printUnitStats();
    }

    public void printBuildingStats() {
        mediator.printBuildingStats();
    }

    public void printResourceStats() {
        mediator.printResourceStats();
    }
}
