package tau.game.units;

public interface Observable {
    void subscribe();
    void unsubscribe();
    void notifyObj();
}
