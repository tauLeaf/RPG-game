package tau.game;

import tau.game.units.UnitType;
import tau.game.util.GameFieldDraw;

public class Main {
    public static void main(String[] args) {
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