package tau.game.field.objects;

import tau.game.logger.LogEvent;
import tau.game.logger.LogLevelType;
import tau.game.logger.LogSourceType;
import tau.game.logger.Logger;
import tau.game.save_system.data.NeutralObjectData;
import tau.game.units.Unit;
import tau.game.util.strategy.InteractionStrategy;

import java.time.LocalDateTime;

public abstract class NeutralObject {
    protected InteractionStrategy strategy;
    protected int x;
    protected int y;

    protected NeutralObject() {}

    public NeutralObject(InteractionStrategy strategy) {
        this.strategy = strategy;
    }

    public void interact(Unit unit, Logger logger) {
        String message = strategy.apply(unit);

        logger.log(new LogEvent(LocalDateTime.now(), LogLevelType.INFO, LogSourceType.ENV, message));
    }

    public void setStrategy(InteractionStrategy strategy) {
        this.strategy = strategy;
    }

    public abstract NeutralObject copy();

    public NeutralObjectData getNeutralObjectData() {
        NeutralObjectData neutralObjectData = new NeutralObjectData();

        neutralObjectData.setStrategy(strategy);
        neutralObjectData.setX(x);
        neutralObjectData.setY(y);

        return neutralObjectData;
    }
}
