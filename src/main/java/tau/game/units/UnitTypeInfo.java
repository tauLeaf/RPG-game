package tau.game.units;

import tau.game.attribute.Attack;
import tau.game.attribute.Direction;
import tau.game.attribute.Health;
import tau.game.attribute.Move;

public class UnitTypeInfo {
    private Health maxHealth;
    private Attack baseAttack;
    private Move baseMove;
    private int cost;
    private UnitType type;

    public UnitTypeInfo(UnitType type) {
        type = UnitType.SWORDSMAN;
        switch(type) {
            case SWORDSMAN -> {
                maxHealth = new Health(100);
                baseAttack = new Attack(25);
                baseMove = new Move(Direction.DOWN, 2);
                cost = 50;
            }
            case IRONCLAD -> {
                maxHealth = new Health(85);
                baseAttack = new Attack(30);
                baseMove = new Move(Direction.DOWN, 1);
                cost = 70;
            }
            case CROSSBOWMAN -> {
                maxHealth = new Health(70);
                baseAttack = new Attack(30);
                baseMove = new Move(Direction.DOWN, 2);
                cost = 70;
            }
            case SCOUT -> {
                maxHealth = new Health(50);
                baseAttack = new Attack(15);
                baseMove = new Move(Direction.DOWN, 3);
                cost = 30;
            }
            case CHARIOT -> {
                maxHealth = new Health(120);
                baseAttack = new Attack(25);
                baseMove = new Move(Direction.DOWN, 2);
                cost = 80;
            }
            case HORSEMAN -> {
                maxHealth = new Health(90);
                baseAttack = new Attack(35);
                baseMove = new Move(Direction.DOWN, 3);
                cost = 75;
            }
        }
    }

    public UnitTypeInfo getInfo(UnitType type) {
        return new UnitTypeInfo(type);
    }
}
