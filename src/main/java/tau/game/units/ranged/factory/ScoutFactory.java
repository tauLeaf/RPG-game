package tau.game.units.ranged.factory;

import tau.game.logger.Logger;
import tau.game.units.Unit;
import tau.game.units.UnitFactory;
import tau.game.units.ranged.Scout;

public class ScoutFactory implements UnitFactory {
    @Override
    public Unit createUnit(int x, int y, Logger logger) {
        return new Scout(x, y, logger);
    }
}
