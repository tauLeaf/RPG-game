package tau.game;

public interface GameFacade {
    void createUnit();
    void moveUnit();
    void attack();
    void collectResource();
    void heal();
    void buildBuilding();
    void research();
    void distributeResource();
    void produceUnit();
    void getStats();
}
