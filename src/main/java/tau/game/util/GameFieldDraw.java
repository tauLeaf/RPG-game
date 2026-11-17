package tau.game.util;

import tau.game.field.GameField;
import tau.game.field.Tile;
import tau.game.field.terrain.Flat;
import tau.game.field.terrain.Forest;
import tau.game.field.terrain.Hill;
import tau.game.field.terrain.Mountains;
import tau.game.units.cavalry.Chariot;
import tau.game.units.cavalry.Horseman;
import tau.game.units.infantry.Ironclad;
import tau.game.units.infantry.Swordsman;
import tau.game.units.ranged.Crossbowman;
import tau.game.units.ranged.Scout;

public class GameFieldDraw {

    public GameFieldDraw() {

    }

    public static void drawField(GameField field) {
        int width = field.getTiles().getWidth();
        int height = field.getTiles().getHeight();

        for (int x = width + 2; x > 0; x--) {
            System.out.print("X  ");
        }
        System.out.println();

        for (int y = height - 1; y >= 0; y--) {
            System.out.print("✕");
            for (int x = 0; x < width; x++) {
                drawTile(field.getTiles().getTile(x, y));
            }
            System.out.println("  ✕");
        }

        for (int x = width + 2; x > 0; x--) {
            System.out.print("X  ");
        }
        System.out.println("\n");
    }

    //TODO: change to SOLID pattern
    public static void drawTile(Tile tile) {
        if (tile.getUnit() != null) {
            switch (tile.getUnit()) {
                case Swordsman swordsman -> System.out.print("\u001B[31m" + "  S" + "\u001B[0m");
                case Ironclad ironclad -> System.out.print("\u001B[31m" + "  I" + "\u001B[0m");
                case Crossbowman crossbowman -> System.out.print("\u001B[33m" + "  C" + "\u001B[0m");
                case Scout scout -> System.out.print("\u001B[34m" + "  u" + "\u001B[0m");
                case Chariot chariot -> System.out.print("\u001B[35m" + "  a" + "\u001B[0m");
                case Horseman horseman -> System.out.print("\u001B[36m" + "  H" + "\u001B[0m");
                default -> System.out.print("   ");
            }
        }
        else {
            switch (tile.getTerrain()) {
                case Flat flat -> System.out.print("  -");
                case Forest forest -> System.out.print("\u001B[32m" + "  *" + "\u001B[0m");
                case Hill hill -> System.out.print("\u001B[37m" + "  ^" + "\u001B[0m");
                case Mountains mountains -> System.out.print("\u001B[37m" + "  /" + "\u001B[0m");
                default -> System.out.print("   !");
            }
        }
    }
}
