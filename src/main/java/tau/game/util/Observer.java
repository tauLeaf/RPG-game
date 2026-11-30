package tau.game.util;

import tau.game.units.UnitEvent;

public interface Observer {
    void onUnitEvent(UnitEvent event);
}
