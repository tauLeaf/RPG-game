package tau.game.field.buildings;

public class TrainingCamp extends Building {

    @Override
    public Building copy() {
        return new TrainingCamp();
    }

    @Override
    public String toString() {
        return "TrainingCamp, id=" + id;
    }
}
