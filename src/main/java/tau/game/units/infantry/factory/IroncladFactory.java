package tau.game.units.infantry.factory;

import tau.game.logger.Logger;
import tau.game.units.Unit;
import tau.game.units.UnitFactory;
import tau.game.units.infantry.Ironclad;

public class IroncladFactory implements UnitFactory {
    @Override
    public Unit createUnit(int x, int y, Logger logger) {
        return new Ironclad(x, y, logger);
    }
}
