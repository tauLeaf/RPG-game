package tau.game.util.command;

public class CommandInfo {
    public static void printCreateCommandInfo() {
        System.out.println("  create <unitType> at <x>,<y> -- create free unit at x,y:");
        System.out.println("    <unitType> -- swordsman, ironclad, crossbowman, scout, chariot, horseman");
        System.out.println("    <x> -- 0 <= x < field.width");
        System.out.println("    <y> -- 0 <= y < field.height");
        System.out.println();
    }

    public static void printAttackCommandInfo() {
        System.out.println("  attack unit <id> target <id> -- idUnit attacks targetUnit:");
        System.out.println("    <id> -- integer");
        System.out.println();
    }

    public static void printBuildBuildingCommandInfo() {
        System.out.println("  build <buildingType> at <x>,<y> -- build a building in x,y");
        System.out.println("    <buildingType> -- barracks, trainingCamp");
        System.out.println("    <x> -- 0 <= x < field.width");
        System.out.println("    <y> -- 0 <= y < field.height");
        System.out.println();
    }

    public static void printCollectCommantInfo() {
        System.out.println("  collect unit <id> from <x>,<y> -- take resource from tile in x,y");
        System.out.println("    <id> -- integer");
        System.out.println("    <x> -- 0 <= x < field.width");
        System.out.println("    <y> -- 0 <= y < field.height");
        System.out.println();
    }

    public static void printHealCommandInfo() {
        System.out.println("  heal unit <id> -- heal unit itself");
        System.out.println("    <id> -- integer");
        System.out.println();
    }

    public static void printMoveCommandInfo() {
        System.out.println("  move unit <id> to <direction> -- unit moves to directions while he have speed");
        System.out.println("    <id> -- integer");
        System.out.println("    <direction> -- up, down, left, right");
        System.out.println();
    }

    public static void printProduceCommandInfo() {
        System.out.println("  produce <unitType> at <x>,<y> -- create unit and spends resource at x,y");
        System.out.println("    <unitType> -- swordsman, ironclad, crossbowman, scout, chariot, horseman");
        System.out.println("    <x> -- 0 <= x < field.width");
        System.out.println("    <y> -- 0 <= y < field.height");
        System.out.println();
    }

    public static void printResearchCommandInfo() {
        System.out.println("  research -- base conducts research and increase researchLevel by 1");
        System.out.println();
    }

    public static void printHelpCommandInfo() {
        System.out.println("  help -- give information about all commands");
        System.out.println();
    }

    public static void printDistributeCommandInfo() {
        System.out.println("  distribute <act> <amount> -- store resource in or out base storage");
        System.out.println("    <act> -- put, pull");
        System.out.println("    <amount> -- integer");
        System.out.println();
    }

    public static void printStatsCommandInfo() {
        System.out.println("  stats <infoType> -- print info about units, building, resources or all in one");
        System.out.println("    <infoType> -- <empty>, units, buildings, resources");
        System.out.println();
    }
}
