package tau.game.field.objects;

import tau.game.util.strategy.ResourceStrategy;

public class Resource extends NeutralObject {
    public Resource() {
        super(new ResourceStrategy());
    }

    @Override
    public NeutralObject copy() {
        return new Resource();
    }
}
