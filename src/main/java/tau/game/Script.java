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

public class Script {
    public static void script1() {
        GameController game = new GameController(16, 16);
        game.createBase(0, 0);

        game.addUnit(UnitType.SWORDSMAN, 1, 1);
        game.addUnit(UnitType.IRONCLAD, 2, 2);
        game.addUnit(UnitType.CHARIOT, 5, 6);

        GameFieldDraw.drawField(game);
    }

    public static void script2() {
        GameController game1 = new GameController(8, 8);
        game1.createBase(0, 0);

        GameController game2 = game1.copyGameController();
        game2.createBase(0, 0);

        game1.addUnit(UnitType.SWORDSMAN, 0, 0);
        game1.addUnit(UnitType.IRONCLAD, 0, 7);

        game2.addUnit(UnitType.CROSSBOWMAN, 3, 3);
        game2.addUnit(UnitType.SCOUT, 6, 7);

        GameFieldDraw.drawField(game1);
        GameFieldDraw.drawField(game2);
    }

    public static void script3() {
        GameController game = new GameController(8, 8);
        game.createBase(0, 0);

        game.addUnit(UnitType.SWORDSMAN, 1, 1);
        game.addUnit(UnitType.IRONCLAD, 2, 2);
        game.addUnit(UnitType.CHARIOT, 5, 6);

        GameFieldDraw.drawField(game);

        GameFieldIterator iterator = new GameFieldIterator(game.getField());
//        iterator.next();
        int i = 0;
        while (iterator.hasNext()) {
//            if (i == 1) {
//                game.getField().removeUnit(3, 3);
//            }
            System.out.println(iterator.next());
            i++;
        }
    }

    public static void script4() {
        System.out.println("<" + "-".repeat(80) + ">");
        System.out.println("\nПервый сценарий: создание базы, создание юнитов через базу и размещение на карте\n");

        GameController game = new GameController(16, 16);
        game.createBase(0, 0);

        game.addUnit(UnitType.SWORDSMAN, 1, 1);
        game.addUnit(UnitType.IRONCLAD, 0, 0);
        game.addUnit(UnitType.CHARIOT, 5, 6);

        GameFieldDraw.drawField(game);

        System.out.println("<" + "-".repeat(80) + ">\n");
    }

    public static void script5() {
        System.out.println("Второй сценарий: перемещение юнитов по разному ландафту с проферкой Proxy\n");

        GameController game = new GameController(8, 8);
        game.createBase(0, 0);

        for (int i = 0; i < game.getHeight(); i++) {
            game.getTile(2, i).setTerrain(new Mountains());
        }

        game.addUnit(UnitType.SWORDSMAN, 1, 1);
        game.addUnit(UnitType.SCOUT, 1, 2);
        game.addUnit(UnitType.CHARIOT, 1, 3);

        GameFieldDraw.drawField(game);

        game.moveUnit(game.getUnit(4), Direction.RIGHT);
        game.moveUnit(game.getUnit(5), Direction.RIGHT);
        game.moveUnit(game.getUnit(6), Direction.RIGHT);

        GameFieldDraw.drawField(game);

        System.out.println("<" + "-".repeat(80) + ">\n");
    }

    public static void script6() {
        System.out.println("Третий сценарий: показать нейтральные объекты и Strategy через именованные операции" +
                "или осмысленные перегрузки\n");

        GameController game = new GameController(8, 8);
        game.createBase(0, 0);

        game.setNeutralObjectAt(new Artifact(), 2, 1);
        game.setNeutralObjectAt(new Camp(), 2, 2);
        game.setNeutralObjectAt(new Cart(), 2, 3);
        game.setNeutralObjectAt(new Resource(), 2, 4);

        game.addUnit(UnitType.SWORDSMAN, 1, 1);
        game.addUnit(UnitType.SCOUT, 1, 2);
        game.addUnit(UnitType.CHARIOT, 1, 3);

        GameFieldDraw.drawField(game);

        game.moveUnit(game.getUnit(7), Direction.RIGHT);
        game.moveUnit(game.getUnit(8), Direction.RIGHT);
        game.moveUnit(game.getUnit(9), Direction.RIGHT);

        System.out.println("<" + "-".repeat(80) + ">\n");
    }

    public static void script7() {
        System.out.println("Четвёртый сценарий: уничтожение юнита с уведомлением базы через Observer\n");

        GameController game = new GameController(8, 8);
        game.createBase(0, 0);

        game.addUnit(UnitType.SWORDSMAN, 1, 1);
        game.addUnit(UnitType.SCOUT, 1, 2);
        game.addUnit(UnitType.CHARIOT, 1, 3);

        GameFieldDraw.drawField(game);

        game.removeUnit(10);
        game.removeUnit(11);
        game.removeUnit(12);

        GameFieldDraw.drawField(game);
    }
}
