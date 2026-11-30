package tau.game.field.objects;

import tau.game.util.strategy.HealthRestoreStrategy;

public class Camp extends NeutralObject {
    public Camp() {
        super(new HealthRestoreStrategy());
    }

    @Override
    public NeutralObject copy() {
        return new Camp();
    }
}
