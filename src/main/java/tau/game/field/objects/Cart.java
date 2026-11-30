package tau.game.field.objects;

import tau.game.util.strategy.SpeedBoostStrategy;

public class Cart extends NeutralObject {
    public Cart() {
        super(new SpeedBoostStrategy());
    }

    @Override
    public NeutralObject copy() {
        return new Cart();
    }
}
