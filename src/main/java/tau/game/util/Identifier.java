package tau.game.util;

public class Identifier {
    public static final int ID_GENERATION_STEP = 1;
    public static int lastId = 0;

    public static int generateId() {
        lastId += ID_GENERATION_STEP;
        return lastId;
    }
}
