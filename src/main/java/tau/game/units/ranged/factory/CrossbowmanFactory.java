package tau.game.units.ranged.factory;

import tau.game.logger.Logger;
import tau.game.units.Unit;
import tau.game.units.UnitFactory;
import tau.game.units.ranged.Crossbowman;

public class CrossbowmanFactory implements UnitFactory {
    @Override
    public Unit createUnit(int x, int y, Logger logger) {
        return new Crossbowman(x, y, logger);
    }
}
