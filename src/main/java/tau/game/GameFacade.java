package tau.game;

import com.fasterxml.jackson.core.JsonProcessingException;
import tau.game.attribute.Direction;
import tau.game.field.buildings.BuildingType;
import tau.game.logger.*;
import tau.game.save_system.GameEngine;
import tau.game.save_system.GameLoader;
import tau.game.save_system.GameMemento;
import tau.game.save_system.GameSaver;
import tau.game.units.Unit;
import tau.game.units.UnitType;
import tau.game.util.GameFieldDraw;
import tau.game.util.command.HelpCommand;
import tau.game.util.handler.*;

import java.io.IOException;
import java.time.LocalDateTime;

public class GameFacade {
    private GameMediator mediator;
    private LoggingProxy logger;
    private GameEngine gameEngine;

    public GameFacade(GameMediator mediator, LoggingProxy logger) {
        this.mediator = mediator;
        this.logger = logger;
    }

    public void processInput(String input) throws IOException {
        String[] tokens = input.split(" ");

        if (tokens.length == 0) {
            System.out.println("Empty command");
            logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.WARNING, LogSourceType.USER,
                    "Command from user is empty. ProcessInput aborted."));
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
                .setNext(new SetLoggerHandler(this, null))
                .setNext(new SetFormatterHandler(this, null))
                .setNext(new SaveHandler(this, logger))
                .setNext(new LoadHandler(this, logger))
                .setNext(new StatsHandler(this, logger));

        handler.handle(tokens);
    }

    public void createFreeUnit(UnitType type, int x, int y) {
        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                "create " + type + " at " + x + "," + y));

        mediator.createUnit(type, x, y);
    }

    public void produceUnit(UnitType type, int x, int y) {
        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                "produce " + type + " at " + x + "," + y));

        mediator.produceUnit(type, x, y);
    }

    public void moveUnit(int unitId, Direction direction) {
        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                "move unit " + unitId + " to " + direction));

        mediator.moveUnit(unitId, direction);
    }

    public void attack(int unitId, int targetId) {
        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                "attack unit " + unitId + " target " + targetId));

        mediator.attack(unitId, targetId);
    }

    public void collectResource(int unitId, int x, int y) {
        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                "collect unit " + unitId + " from " + x + "," + y));

        mediator.collectResource(unitId, x, y);
    }

    public void heal(int unitId) {
        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                "heal unit " + unitId));

        mediator.heal(unitId);
    }

    public void buildBuilding(BuildingType type, int x, int y) {
        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                "build " + type + " at " + x + "," + y));

        mediator.createBuilding(type, x, y);
    }

    public void research() {
        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                "research in base (training_camp)"));

        mediator.research();
    }

    public void distributeResource(String act, int amount) {
        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                "distribute " + act + " " + amount));

        mediator.distributeResource(act, amount);
    }

    public void getStats() {
        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                "stats -- print all information"));

        mediator.getStats();
    }

    public void printUnitStats() {
        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                "stats units -- print units information"));

        mediator.printUnitStats();
    }

    public void printBuildingStats() {
        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                "stats building -- print buildings information"));

        mediator.printBuildingStats();
    }

    public void printResourceStats() {
        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                "stats resource -- print resource information"));

        mediator.printResourceStats();
    }

    public void setLogger(String loggerType, String fileName) {
        logger.setLoggerFromString(loggerType, fileName);
    }

    public void setFormatter(String formatterType) {
        logger.setFormatterFromString(formatterType);
    }

    public void save(String fileName) throws JsonProcessingException {
        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                "save " + fileName));

        gameEngine = new GameEngine(mediator.getField(), mediator.getBase(), logger);
        GameSaver.save(gameEngine, fileName, logger);
    }

    public void load(String fileName) throws IOException {
        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER,
                "load " + fileName));

        gameEngine = new GameEngine(mediator.getField(), mediator.getBase(), logger);
        gameEngine.restore(GameLoader.load(fileName, logger));
    }
}
