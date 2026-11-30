package tau.game.util;

import tau.game.units.UnitEvent;

public interface Observable {
    void subscribe(Observer observer);
    void unsubscribe(Observer observer);
    void notifyObjects(UnitEvent event);
}
