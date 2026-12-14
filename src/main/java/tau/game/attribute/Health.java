package tau.game.attribute;

public class Health {
    private int amount;
    private int maxAmount;

    public Health(int amount) {
        if (amount < 0) {
            System.out.println("The value of the Health is < 0. Operation stopped");
            return;
        }
        this.amount = amount;
        this.maxAmount = 100;
    }

    public int getAmount() {
        return amount;
    }

    public void increaseAmount(int amount) {
        if (amount < 0) {
            System.out.println("The value of the increase amount is < 0. Operation stopped");
            return;
        }
        this.amount = Math.min(maxAmount, this.amount + amount);
    }

    public void decreaseAmount(int amount) {
        if (amount < 0) {
            System.out.println("The value of the decrease amount is < 0. Operation stopped");
            return;
        }
        if (amount > this.amount) {
            this.amount = 0;
            System.out.println("Over damage");
            return;
        }
        this.amount -= amount;
    }

    public boolean isZero() { return amount == 0; }

    @Override
    public String toString() {
        return "health=" + amount;
    }
}
