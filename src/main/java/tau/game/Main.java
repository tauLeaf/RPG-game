package tau.game;

import tau.game.field.GameField;
import tau.game.field.terrain.Forest;
import tau.game.field.terrain.Hill;
import tau.game.field.terrain.Mountains;
import tau.game.units.cavalry.factory.ChariotFactory;
import tau.game.units.cavalry.factory.HorsemanFactory;
import tau.game.units.infantry.factory.IroncladFactory;
import tau.game.units.ranged.factory.CrossbowmanFactory;
import tau.game.units.ranged.factory.ScoutFactory;
import tau.game.util.GameFieldDraw;
import tau.game.units.infantry.factory.SwordsmanFactory;
import tau.game.util.GameFieldIterator;
import tau.game.util.math.MathOperations;
import tau.game.util.math.Point;

public class Main {
    public static void main(String[] args) {
        GameField field = new GameField(8, 8);

        field.addUnit(new SwordsmanFactory(), 0, 0);
        field.addUnit(new IroncladFactory(), 0, 7);
        field.addUnit(new CrossbowmanFactory(), 3, 3);
        field.addUnit(new ScoutFactory(), 6, 7);
        field.addUnit(new ChariotFactory(), 3, 4);
        field.addUnit(new HorsemanFactory(), 1, 5);

        field.getTiles().getTile(0, 1).setTerrain(new Hill());
        field.getTiles().getTile(2, 0).setTerrain(new Forest());

        System.out.println(field.getUnit(0).getId());
        System.out.println(field.getUnit(1).getId());
        System.out.println(field.getUnit(1).getId());
        System.out.println(field.getUnit(2).getId());


        GameFieldDraw.drawField(field);
    }
}