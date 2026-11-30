package tau.game;

import tau.game.field.GameController;
import tau.game.units.UnitType;
import tau.game.units.cavalry.factory.ChariotFactory;
import tau.game.units.cavalry.factory.HorsemanFactory;
import tau.game.units.infantry.factory.IroncladFactory;
import tau.game.units.infantry.factory.SwordsmanFactory;
import tau.game.units.ranged.factory.CrossbowmanFactory;
import tau.game.units.ranged.factory.ScoutFactory;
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
}
