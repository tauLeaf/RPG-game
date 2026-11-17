package tau.game.units.infantry;

import tau.game.attribute.*;
import tau.game.units.Unit;
import tau.game.units.UnitType;

public class Ironclad extends Infantry {
    public Ironclad(int x, int y) {
        super(x, y);

        attack = new Attack(30);
        armor = new Armor(3);
        health = new Health(85);
        move = new Move(Direction.DOWN, 1);
    }

    public Ironclad(int x, int y, int attack, int armor, int health, Move move) {
        super(x, y, attack, armor, health, move);
    }

    @Override
    public void attack(Unit enemy) {
        System.out.println("Ironclad is attacking");
    }

    @Override
    public void defend() {
        System.out.println("Ironclad is defending");
    }

    @Override
    public Unit clone() {
        return new Ironclad(this.x, this.y, attack.getAmount(), armor.getAmount(), health.getAmount(), move.copy());
    }

    @Override
    public UnitType getType() {
        return UnitType.IRONCLAD;
    }

    @Override
    public String toString() {
        return "This is Ironclad in (" + this.getX() + ", " + this.getY() + ")";
    }
}
