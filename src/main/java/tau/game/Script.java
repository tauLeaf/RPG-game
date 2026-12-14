package tau.game;

import tau.game.attribute.Direction;
import tau.game.field.objects.Artifact;
import tau.game.field.objects.Camp;
import tau.game.field.objects.Cart;
import tau.game.field.objects.Resource;
import tau.game.field.terrain.Mountains;
import tau.game.units.UnitType;
import tau.game.util.GameFieldDraw;
import tau.game.util.GameFieldIterator;

import java.util.Scanner;

public class Script {
//    public static void script1() {
//        GameMediator game = new GameMediator(16, 16);
//        game.createBase(0, 0);
//
//        game.createUnit(UnitType.SWORDSMAN, 1, 1);
//        game.createUnit(UnitType.IRONCLAD, 2, 2);
//        game.createUnit(UnitType.CHARIOT, 5, 6);
//
//        GameFieldDraw.drawField(game);
//    }
//
//    public static void script2() {
//        GameMediator game1 = new GameMediator(8, 8);
//        game1.createBase(0, 0);
//
//        GameMediator game2 = game1.copyGameController();
//        game2.createBase(0, 0);
//
//        game1.createUnit(UnitType.SWORDSMAN, 0, 0);
//        game1.createUnit(UnitType.IRONCLAD, 0, 7);
//
//        game2.createUnit(UnitType.CROSSBOWMAN, 3, 3);
//        game2.createUnit(UnitType.SCOUT, 6, 7);
//
//        GameFieldDraw.drawField(game1);
//        GameFieldDraw.drawField(game2);
//    }
//
//    public static void script3() {
//        GameMediator game = new GameMediator(8, 8);
//        game.createBase(0, 0);
//
//        game.createUnit(UnitType.SWORDSMAN, 1, 1);
//        game.createUnit(UnitType.IRONCLAD, 2, 2);
//        game.createUnit(UnitType.CHARIOT, 5, 6);
//
//        GameFieldDraw.drawField(game);
//
//        GameFieldIterator iterator = new GameFieldIterator(game.getField());
////        iterator.next();
//        int i = 0;
//        while (iterator.hasNext()) {
////            if (i == 1) {
////                game.getField().removeUnit(3, 3);
////            }
//            System.out.println(iterator.next());
//            i++;
//        }
//    }
//
//    public static void script4() {
//        System.out.println("<" + "-".repeat(80) + ">");
//        System.out.println("\nПервый сценарий: создание базы, создание юнитов через базу и размещение на карте\n");
//
//        GameMediator game = new GameMediator(16, 16);
//        game.createBase(0, 0);
//
//        game.createUnit(UnitType.SWORDSMAN, 1, 1);
//        game.createUnit(UnitType.IRONCLAD, 0, 0);
//        game.createUnit(UnitType.CHARIOT, 5, 6);
//
//        GameFieldDraw.drawField(game);
//
//        System.out.println("<" + "-".repeat(80) + ">\n");
//    }
//
//    public static void script5() {
//        System.out.println("Второй сценарий: перемещение юнитов по разному ландафту с проферкой Proxy\n");
//
//        GameMediator game = new GameMediator(8, 8);
//        game.createBase(0, 0);
//
//        for (int i = 0; i < game.getHeight(); i++) {
//            game.getTile(2, i).setTerrain(new Mountains());
//        }
//
//        game.createUnit(UnitType.SWORDSMAN, 1, 1);
//        game.createUnit(UnitType.SCOUT, 1, 2);
//        game.createUnit(UnitType.CHARIOT, 1, 3);
//
//        GameFieldDraw.drawField(game);
//
//        game.moveUnit(4, Direction.RIGHT);
//        game.moveUnit(5, Direction.RIGHT);
//        game.moveUnit(6, Direction.RIGHT);
//
//        GameFieldDraw.drawField(game);
//
//        System.out.println("<" + "-".repeat(80) + ">\n");
//    }
//
//    public static void script6() {
//        System.out.println("Третий сценарий: показать нейтральные объекты и Strategy через именованные операции" +
//                "или осмысленные перегрузки\n");
//
//        GameMediator game = new GameMediator(8, 8);
//        game.createBase(0, 0);
//
//        game.setNeutralObjectAt(new Artifact(), 2, 1);
//        game.setNeutralObjectAt(new Camp(), 2, 2);
//        game.setNeutralObjectAt(new Cart(), 2, 3);
//        game.setNeutralObjectAt(new Resource(game.getTile(2, 4)), 2, 4);
//
//        game.createUnit(UnitType.SWORDSMAN, 1, 1);
//        game.createUnit(UnitType.SCOUT, 1, 2);
//        game.createUnit(UnitType.CHARIOT, 1, 3);
//
//        GameFieldDraw.drawField(game);
//
//        game.moveUnit(7, Direction.RIGHT);
//        game.moveUnit(8, Direction.RIGHT);
//        game.moveUnit(9, Direction.RIGHT);
//
//        System.out.println("<" + "-".repeat(80) + ">\n");
//    }
//
//    public static void script7() {
//        System.out.println("Четвёртый сценарий: уничтожение юнита с уведомлением базы через Observer\n");
//
//        GameMediator game = new GameMediator(8, 8);
//        game.createBase(0, 0);
//
//        game.createUnit(UnitType.SWORDSMAN, 1, 1);
//        game.createUnit(UnitType.SCOUT, 1, 2);
//        game.createUnit(UnitType.CHARIOT, 1, 3);
//
//        GameFieldDraw.drawField(game);
//
//        game.removeUnit(10);
//        game.removeUnit(11);
//        game.removeUnit(12);
//
//        GameFieldDraw.drawField(game);
//    }
//
//    //lab3
//
//    public static void mainScript() {
//        GameMediator mediator = new GameMediator(8, 8);
//        mediator.createBase(0, 0);
//
//        GameFacade facade = new GameFacade(mediator);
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
//    public static void script8() {
//        GameMediator mediator = new GameMediator(8, 8);
//        mediator.createBase(0, 0);
//
//        GameFacade facade = new GameFacade(mediator);
//
//        GameFieldDraw.drawField(mediator);
//
//        String input = "create swordsman at 5,5";
//
//        facade.processInput(input);
//
//        input = "create chariot at 5,3";
//
//        facade.processInput(input);
//
//        input = "stats";
//
//        facade.processInput(input);
//
//        GameFieldDraw.drawField(mediator);
//    }
//
//    public static void script9() {
//        GameMediator mediator = new GameMediator(8, 8);
//        mediator.createBase(0, 0);
//
//        GameFacade facade = new GameFacade(mediator);
//
//        GameFieldDraw.drawField(mediator);
//
//        String input = "build barracks at 5,5";
//
//        facade.processInput(input);
//
//        input = "research";
//
//        facade.processInput(input);
//
//        input = "produce swordsman at 1,1";
//
//        facade.processInput(input);
//
//        GameFieldDraw.drawField(mediator);
//    }
//
//    public static void script10() {
//        GameMediator mediator = new GameMediator(8, 8);
//        mediator.createBase(0, 0);
//        mediator.setNeutralObjectAt(new Camp(), 1, 0);
//        int id = mediator.createUnit(UnitType.SWORDSMAN, 1, 1).getId();
//
//        GameFacade facade = new GameFacade(mediator);
//
//        GameFieldDraw.drawField(mediator);
//
//        String input = "collect unit " + id + " from 1,0";
//
//        facade.processInput(input);
//
//        input = "distribute put 50";
//
//        facade.processInput(input);
//
//        GameFieldDraw.drawField(mediator);
//    }
}
