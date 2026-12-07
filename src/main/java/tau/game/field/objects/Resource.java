package tau.game.field.objects;

import tau.game.field.Tile;
import tau.game.util.strategy.ResourceStrategy;

public class Resource extends NeutralObject {
    public Resource(Tile tile) {
        super(new ResourceStrategy(tile));
    }

    @Override
    public NeutralObject copy() {
        return null;
//        return new Resource();
    }
}
