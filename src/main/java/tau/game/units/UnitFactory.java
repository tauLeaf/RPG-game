package tau.game.units;

import tau.game.logger.Logger;

public interface UnitFactory {
    Unit createUnit(int x, int y, Logger logger);
}