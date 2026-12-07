package tau.game.util;

import tau.game.GameMediator;
import tau.game.field.buildings.Barracks;
import tau.game.field.buildings.Base;
import tau.game.field.Tile;
import tau.game.field.buildings.TrainingCamp;
import tau.game.field.objects.*;
import tau.game.field.terrain.*;
import tau.game.units.UnitType;
import tau.game.units.cavalry.Chariot;
import tau.game.units.cavalry.Horseman;
import tau.game.units.infantry.Ironclad;
import tau.game.units.infantry.Swordsman;
import tau.game.units.ranged.Crossbowman;
import tau.game.units.ranged.Scout;

public class GameFieldDraw {
    public static int TILE_TYPE_COUNT = UnitType.values().length + TerrainType.values().length
            + NeutralObjectType.values().length;

    public static void drawField(GameMediator gameMediator) {
        int width = gameMediator.getField().getWidth();
        int height = gameMediator.getField().getHeight();
        int numberMapLegend = 0;

        for (int x = width + 2; x > 0; x--) {
            System.out.print("X  ");
        }
        drawMapLegend(++numberMapLegend);

        for (int y = height - 1; y >= 0; y--) {
            System.out.print("✕");
            for (int x = 0; x < width; x++) {
                drawTile(gameMediator.getField().getTile(x, y));
            }
            System.out.print("  ✕  ");

            drawMapLegend(++numberMapLegend);
        }

        for (int x = width + 2; x > 0; x--) {
            System.out.print("X  ");
        }
        drawMapLegend(++numberMapLegend);

        if (height < TILE_TYPE_COUNT) {
            for (int y = TILE_TYPE_COUNT - height; y > 1; y--) {
                System.out.print(" ".repeat(width*3 + 2*3));
                drawMapLegend(++numberMapLegend);
            }
        }
        System.out.println("\n");
//        System.out.println("\n<" + "-".repeat(80) + ">\n");
    }

    public static void drawTile(Tile tile) {
        if (tile.getBuilding() != null) {
            switch (tile.getBuilding()) {
                case Base base -> System.out.print("\u001B[31m" + "  B" + "\u001B[0m");
                case Barracks barracks -> System.out.print("\u001B[31m" + "  :" + "\u001B[0m");
                case TrainingCamp trainingCamp -> System.out.print("\u001B[31m" + "  ;" + "\u001B[0m");
                default -> System.out.print("  !");
            }
        }
        else if (tile.getUnit() != null) {
            switch (tile.getUnit()) {
                case Swordsman swordsman -> System.out.print("\u001B[31m" + "  S" + "\u001B[0m");
                case Ironclad ironclad -> System.out.print("\u001B[31m" + "  I" + "\u001B[0m");
                case Crossbowman crossbowman -> System.out.print("\u001B[33m" + "  C" + "\u001B[0m");
                case Scout scout -> System.out.print("\u001B[34m" + "  u" + "\u001B[0m");
                case Chariot chariot -> System.out.print("\u001B[35m" + "  a" + "\u001B[0m");
                case Horseman horseman -> System.out.print("\u001B[36m" + "  H" + "\u001B[0m");
                default -> System.out.print("  !");
            }
        }
        else if (tile.getObject() != null) {
            switch (tile.getObject()) {
                case Artifact artifact -> System.out.print("\u001B[33m" + "  @" + "\u001B[0m");
                case Camp camp -> System.out.print("\u001B[33m" + "  =" + "\u001B[0m");
                case Cart cart -> System.out.print("\u001B[33m" + "  <" + "\u001B[0m");
                case Resource resource -> System.out.print("\u001B[33m" + "  +" + "\u001B[0m");
                default -> System.out.print("  !");
            }
        }
        else {
            switch (tile.getTerrain()) {
                case Flat flat -> System.out.print("  -");
                case Forest forest -> System.out.print("\u001B[32m" + "  *" + "\u001B[0m");
                case Hill hill -> System.out.print("\u001B[37m" + "  ^" + "\u001B[0m");
                case Mountains mountains -> System.out.print("\u001B[37m" + "  /" + "\u001B[0m");
                default -> System.out.print("  !");
            }
        }
    }

    public static void drawMapLegend(int numberMapLegend) {
        System.out.print(" ".repeat(8));
        switch (numberMapLegend) {
            case 1 -> System.out.println("- -- flat terrain");
            case 2 -> System.out.println("* -- forest terrain");
            case 3 -> System.out.println("^ -- hill terrain");
            case 4 -> System.out.println("/ -- mountain terrain");
            case 5 -> System.out.println("B -- base");
            case 6 -> System.out.println("S -- swordsman");
            case 7 -> System.out.println("I -- ironclad");
            case 8 -> System.out.println("C -- crossbowman");
            case 9 -> System.out.println("u -- scout");
            case 10 -> System.out.println("a -- chariot");
            case 11 -> System.out.println("H -- horseman");
            case 12 -> System.out.println("@ -- artifact");
            case 13 -> System.out.println("= -- camp");
            case 14 -> System.out.println("< -- cart");
            case 15 -> System.out.println("+ -- resource");
            default -> {
                System.out.println();
            }
        }
    }
}
