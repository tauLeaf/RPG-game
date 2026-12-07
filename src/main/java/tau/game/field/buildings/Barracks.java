package tau.game.field.buildings;

public class Barracks extends Building {


    public Barracks copy() {
        return new Barracks();
    }

    @Override
    public String toString() {
        return "Barracks, id=" + id + "";
    }
}
