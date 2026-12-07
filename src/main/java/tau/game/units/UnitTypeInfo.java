package tau.game.units;

import tau.game.attribute.Attack;
import tau.game.attribute.Direction;
import tau.game.attribute.Health;

import java.util.HashMap;
import java.util.Map;

public class UnitTypeInfo {
    private Health maxHealth;
    private Attack baseAttack;
    private int baseSpeed;
    private int cost;
    private UnitType type;

    public static Map<UnitType, UnitTypeInfo> unitTypes = new HashMap<>();

    public UnitTypeInfo() {}

    private UnitTypeInfo(UnitType type) {
        this.type = type;
        switch(type) {
            case SWORDSMAN -> {
                maxHealth = new Health(100);
                baseAttack = new Attack(25);
                baseSpeed = 2;
                cost = 50;
            }
            case IRONCLAD -> {
                maxHealth = new Health(85);
                baseAttack = new Attack(30);
                baseSpeed = 1;
                cost = 70;
            }
            case CROSSBOWMAN -> {
                maxHealth = new Health(70);
                baseAttack = new Attack(30);
                baseSpeed = 2;
                cost = 70;
            }
            case SCOUT -> {
                maxHealth = new Health(50);
                baseAttack = new Attack(15);
                baseSpeed = 3;
                cost = 30;
            }
            case CHARIOT -> {
                maxHealth = new Health(120);
                baseAttack = new Attack(25);
                baseSpeed = 2;
                cost = 80;
            }
            case HORSEMAN -> {
                maxHealth = new Health(90);
                baseAttack = new Attack(35);
                baseSpeed = 3;
                cost = 75;
            }
        }
    }

    static {
        unitTypes.put(UnitType.SWORDSMAN, new UnitTypeInfo(UnitType.SWORDSMAN));
        unitTypes.put(UnitType.IRONCLAD, new UnitTypeInfo(UnitType.IRONCLAD));
        unitTypes.put(UnitType.CROSSBOWMAN, new UnitTypeInfo(UnitType.CROSSBOWMAN));
        unitTypes.put(UnitType.SCOUT, new UnitTypeInfo(UnitType.SCOUT));
        unitTypes.put(UnitType.CHARIOT, new UnitTypeInfo(UnitType.CHARIOT));
        unitTypes.put(UnitType.HORSEMAN, new UnitTypeInfo(UnitType.HORSEMAN));
    }

    public int getCost() {
        return cost;
    }

    public static UnitTypeInfo getInfo(UnitType type) {
        return unitTypes.get(type);
    }
}
