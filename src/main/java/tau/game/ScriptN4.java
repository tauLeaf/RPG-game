package tau.game;

import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.LoggingProxy;
import tau.game.util.GameFieldDraw;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.Scanner;

public class ScriptN4 {
    public static void scriptMain() throws IOException {
        LoggingProxy logger = new LoggingProxy();
        logger.setLoggerFromString("console", "game.log");
        logger.setFormatterFromString("text");

        GameMediator mediator = new GameMediator(8, 8, logger);
        mediator.createBase(0, 0);

        GameFacade facade = new GameFacade(mediator, logger);

        Scanner scanner = new Scanner(System.in);
        String input = "";

        while (!input.equals("exit")) {
            System.out.print("input: ");
            input = scanner.nextLine();

            facade.processInput(input);

            GameFieldDraw.drawField(mediator);
        }
    }

    public static void script1() throws IOException {
        LoggingProxy logger = new LoggingProxy();
        logger.setLoggerFromString("console", "game.log");
        logger.setFormatterFromString("text");

        GameMediator mediator = new GameMediator(8, 8, logger);
        mediator.createBase(0, 0);

        GameFacade facade = new GameFacade(mediator, logger);

        facade.processInput("create swordsman at 1,1");
        facade.processInput("move 2 to up");
        facade.processInput("save gameSave.json");

        GameFieldDraw.drawField(mediator);
    }

    public static void script2() throws IOException {
        LoggingProxy logger = new LoggingProxy();
        logger.setLoggerFromString("console", "game.log");
        logger.setFormatterFromString("text");

        GameMediator mediator = new GameMediator(8, 8, logger);
        mediator.createBase(0, 0);

        GameFacade facade = new GameFacade(mediator, logger);

        facade.processInput("load gameSave.json");
        facade.processInput("stats units");

        GameFieldDraw.drawField(mediator);
    }

    public static void script3() throws IOException {
        LoggingProxy logger = new LoggingProxy();
        logger.setLoggerFromString("console", "game.log");
        logger.setFormatterFromString("text");

        GameMediator mediator = new GameMediator(8, 8, logger);
        mediator.createBase(0, 0);

        GameFacade facade = new GameFacade(mediator, logger);

        try (BufferedWriter writer = Files.newBufferedWriter(Path.of("gameSave.json"), StandardCharsets.UTF_8)) {
            writer.write("ERROR STRING 123213123821083701293712");
            writer.newLine();
        } catch (IOException e) {
            throw new RuntimeException("Error", e);
        }

        facade.processInput("load gameSave.json");
        facade.processInput("stats units");

        GameFieldDraw.drawField(mediator);
    }

    public static void script4() throws IOException {
        LoggingProxy logger = new LoggingProxy();
        logger.setLoggerFromString("console", "game.log");
        logger.setFormatterFromString("text");

        GameMediator mediator = new GameMediator(8, 8, logger);
        mediator.createBase(0, 0);

        GameFacade facade = new GameFacade(mediator, logger);

        facade.processInput("create swordsman at 1,1");
        facade.processInput("create ironclad at 2,1");
        facade.processInput("save gameSave1.json");
        facade.processInput("attack unit 2 target 3");
        facade.processInput("load gameSave1.json");
        facade.processInput("stats units");

        GameFieldDraw.drawField(mediator);
    }
}
