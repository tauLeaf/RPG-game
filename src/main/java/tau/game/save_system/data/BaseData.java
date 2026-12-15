package tau.game.save_system.data;

import tau.game.field.buildings.Building;
import tau.game.logger.Logger;

import java.util.ArrayList;

public class BaseData {
    private int x;
    private int y;
    private int currentUnitAmount;
    private int maxUnitAmount;
    private int defenseLevel;
    private int resourceAmount;
    private int storageResourceAmount;
    private boolean canResearch;
    private int researchLevel;
    private int researchCost;
    private int healCost;

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getCurrentUnitAmount() {
        return currentUnitAmount;
    }

    public int getDefenseLevel() {
        return defenseLevel;
    }

    public int getMaxUnitAmount() {
        return maxUnitAmount;
    }

    public int getResourceAmount() {
        return resourceAmount;
    }

    public int getStorageResourceAmount() {
        return storageResourceAmount;
    }

    public boolean isCanResearch() {
        return canResearch;
    }

    public int getResearchLevel() {
        return researchLevel;
    }

    public int getHealCost() {
        return healCost;
    }

    public int getResearchCost() {
        return researchCost;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    private int id;

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setCurrentUnitAmount(int currentUnitAmount) {
        this.currentUnitAmount = currentUnitAmount;
    }

    public void setMaxUnitAmount(int maxUnitAmount) {
        this.maxUnitAmount = maxUnitAmount;
    }

    public void setResourceAmount(int resourceAmount) {
        this.resourceAmount = resourceAmount;
    }

    public void setDefenseLevel(int defenseLevel) {
        this.defenseLevel = defenseLevel;
    }

    public void setStorageResourceAmount(int storageResourceAmount) {
        this.storageResourceAmount = storageResourceAmount;
    }

    public void setCanResearch(boolean canResearch) {
        this.canResearch = canResearch;
    }

    public void setResearchLevel(int researchLevel) {
        this.researchLevel = researchLevel;
    }

    public void setHealCost(int healCost) {
        this.healCost = healCost;
    }

    public void setResearchCost(int researchCost) {
        this.researchCost = researchCost;
    }
}
