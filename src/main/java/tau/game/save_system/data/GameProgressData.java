package tau.game.save_system.data;

public class GameProgressData {
    private int currentResearch;
    private int researchProgress;
    private int productionQueue;
    private int turnNumber;
    private int activeMissions;

    public int getCurrentResearch() {
        return currentResearch;
    }

    public int getResearchProgress() {
        return researchProgress;
    }

    public int getProductionQueue() {
        return productionQueue;
    }

    public int getTurnNumber() {
        return turnNumber;
    }

    public int getActiveMissions() {
        return activeMissions;
    }

    public void setCurrentResearch(int currentResearch) {
        this.currentResearch = currentResearch;
    }

    public void setProductionQueue(int productionQueue) {
        this.productionQueue = productionQueue;
    }

    public void setResearchProgress(int researchProgress) {
        this.researchProgress = researchProgress;
    }

    public void setTurnNumber(int turnNumber) {
        this.turnNumber = turnNumber;
    }

    public void setActiveMissions(int activeMissions) {
        this.activeMissions = activeMissions;
    }
}
