package tau.game.field.objects;

import tau.game.logger.Logger;
import tau.game.units.Unit;
import tau.game.units.UnitType;
import tau.game.util.strategy.AttackBoostStrategy;
import tau.game.util.strategy.HealthRestoreStrategy;
import tau.game.util.strategy.InteractionStrategy;
import tau.game.util.strategy.SpeedBoostStrategy;

public class Artifact extends NeutralObject {
    public Artifact() {
        super(null);
    }

    @Override
    public void interact(Unit unit, Logger logger) {
        setStrategy(pickByCategory(unit));
        super.interact(unit, logger);
    }

    private InteractionStrategy pickByCategory(Unit unit) {
        switch (unit.getType()) {
            case UnitType.SWORDSMAN, UnitType.IRONCLAD, UnitType.CROSSBOWMAN, UnitType.SCOUT -> {
                return new AttackBoostStrategy();
            }
            case UnitType.CHARIOT, UnitType.HORSEMAN -> {
                return new SpeedBoostStrategy();
            }
            default -> {
                return new HealthRestoreStrategy();
            }
        }
    }

    @Override
    public NeutralObject copy() {
        return new Artifact();
    }
}
