package tau.game.units;

import java.time.LocalTime;

public class UnitEvent {
    private EventType type;
    private int unitId;
    private int damage;
    private LocalTime timestamp;

    public UnitEvent(EventType type, int unitId, int damage, LocalTime timestamp) {
        this.type = type;
        this.unitId = unitId;
        this.damage = damage;
        this.timestamp = timestamp;
    }

    public EventType getType() { return type; }

    public int getUnitId() { return unitId; }
}
