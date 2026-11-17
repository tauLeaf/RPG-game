package tau.game.units.infantry;

import tau.game.attribute.*;
import tau.game.units.Unit;
import tau.game.units.UnitType;

public class Swordsman extends Infantry {
    public Swordsman(int x, int y) {
        super(x, y);

        attack = new Attack(25);
        armor = new Armor(3);
        health = new Health(100);
        move = new Move(Direction.UP, 2);
    }

    public Swordsman(int x, int y, int attack, int armor, int health, Move move) {
        super(x, y, attack, armor, health, move);
    }

    @Override
    public void attack(Unit enemy) {
        System.out.println("SwordsmanEnemy have hp = " + enemy.getHealth().getAmount());

        double enemyDamageMultiplier = enemy.getArmor().getArmorMultiplier();
        int damage = (int) (attack.getAmount() * enemyDamageMultiplier);

        enemy.receiveDamage(damage);

        System.out.println("SwordsmanEnemy take " + damage + " and now its hp = " + enemy.getHealth().getAmount());
    }

    @Override
    public void defend() {
        armor.increaseArmor();
        System.out.println("Swordsman is defending: now its armor is " + armor.getAmount());
    }

    @Override
    public Unit clone() {
        return new Swordsman(this.x, this.y, attack.getAmount(), armor.getAmount(), health.getAmount(), move.copy());
    }

    @Override
    public UnitType getType() {
        return UnitType.SWORDSMAN;
    }

    @Override
    public String toString() {
        return "This is Swordsman in (" + this.getX() + ", " + this.getY() + ")";
    }
}
