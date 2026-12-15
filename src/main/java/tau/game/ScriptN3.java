//package tau.game;
//
//import tau.game.logger.LogEvent;
//import tau.game.logger.LogLevelType;
//import tau.game.logger.LogSourceType;
//import tau.game.logger.LoggingProxy;
//import tau.game.util.GameFieldDraw;
//
//import java.time.LocalDateTime;
//import java.util.Scanner;
//
//public class ScriptN3 {
//    public static void scriptMain() {
//        LoggingProxy logger = new LoggingProxy();
//
//        logger.setLoggerFromString("console", "game.log");
//        logger.setFormatterFromString("text");
//
//        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.USER, "message"));
//
//        GameMediator mediator = new GameMediator(8, 8, logger);
//        mediator.createBase(0, 0);
//
//        GameFacade facade = new GameFacade(mediator, logger);
//
//        GameFieldDraw.drawField(mediator);
//
//        Scanner scanner = new Scanner(System.in);
//        String input = "";
//
//        while (!input.equals("exit")) {
//            System.out.print("input: ");
//            input = scanner.nextLine();
//
//            facade.processInput(input);
//
//            GameFieldDraw.drawField(mediator);
//        }
//    }
//
//    public static void script1() {
//        LoggingProxy logger = new LoggingProxy();
//
//        GameMediator mediator = new GameMediator(8, 8, logger);
//        mediator.createBase(0, 0);
//
//        GameFacade facade = new GameFacade(mediator, logger);
//
//        facade.processInput("set_logger console");
//        facade.processInput("set_format text");
//        facade.processInput("create swordsman at 1,1");
//        facade.processInput("move unit 2 to up");
//        facade.processInput("create ironclad at 2,3");
//        facade.processInput("attack unit 2 target 3");
//
//        GameFieldDraw.drawField(mediator);
//    }
//
//    public static void script2() {
//        LoggingProxy logger = new LoggingProxy();
//
//        GameMediator mediator = new GameMediator(8, 8, logger);
//        mediator.createBase(0, 0);
//
//        GameFacade facade = new GameFacade(mediator, logger);
//
//        facade.processInput("set_logger file game.log");
//        facade.processInput("set_format json");
//        facade.processInput("build barracks at 1,1");
//
//        GameFieldDraw.drawField(mediator);
//    }
//
//    public static void script3() {
//        LoggingProxy logger = new LoggingProxy();
//
//        GameMediator mediator = new GameMediator(8, 8, logger);
//        mediator.createBase(0, 0);
//
//        GameFacade facade = new GameFacade(mediator, logger);
//
//        facade.processInput("set_logger null");
//        facade.processInput("set_format text");
//        facade.processInput("create swordsman at 1,1");
//        facade.processInput("set_logger console");
//        facade.processInput("stats");
//
//        GameFieldDraw.drawField(mediator);
//    }
//
//    public static void script4() {
//        LoggingProxy logger = new LoggingProxy();
//
//        GameMediator mediator = new GameMediator(8, 8, logger);
//        mediator.createBase(0, 0);
//
//        GameFacade facade = new GameFacade(mediator, logger);
//
//        facade.processInput("set_logger console");
//        facade.processInput("set_format csv");
//        facade.processInput("create swordsman at 1,1");
//        facade.processInput("set_format text");
//        facade.processInput("create ironclad at 2,2");
//
//        GameFieldDraw.drawField(mediator);
//    }
//}
