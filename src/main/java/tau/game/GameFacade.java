package tau.game;

import tau.game.attribute.Direction;
import tau.game.field.buildings.BuildingType;
import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;
import tau.game.units.Unit;
import tau.game.units.UnitType;
import tau.game.util.GameFieldDraw;
import tau.game.util.command.HelpCommand;
import tau.game.util.handler.*;

import java.time.LocalDateTime;

public class GameFacade {
    private GameMediator mediator;
    private Logger logger;

    public GameFacade(GameMediator mediator, Logger logger) {
        this.mediator = mediator;
        this.logger = logger;
    }

    public void processInput(String input) {
        String[] tokens = input.split(" ");

        if (tokens.length == 0) {
            System.out.println("Empty command");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                    "Command from user is empty"));
            return;
        }

        Handler handler = new CreateHandler(this, logger);
        handler.setNext(new AttackHandler(this, logger))
                .setNext(new BuildHandler(this, logger))
                .setNext(new CollectHandler(this, logger))
                .setNext(new HealHandler(this, logger))
                .setNext(new MoveHandler(this, logger))
                .setNext(new ProduceHandler(this, logger))
                .setNext(new ResearchHandler(this, logger))
                .setNext(new HelpHandler(this, logger))
                .setNext(new DistributeHandler(this, logger))
                .setNext(new StatsHandler(this, logger));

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
