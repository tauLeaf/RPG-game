package tau.game.save_system;

import tau.game.save_system.data.*;

import java.util.ArrayList;
import java.util.List;

public class GameMemento {
    private List<UnitData> unitsData;
    private BaseData baseData;
    private FieldData fieldData;
    private List<NeutralObjectData> neutralObjectData;
    private GameProgressData gameProgressData;
    private int version;
    private long checksum;

    public void setUnitsData(List<UnitData> unitsData) {
        this.unitsData = unitsData;
    }

    public void setBaseData(BaseData baseData) {
        this.baseData = baseData;
    }

    public void setFieldData(FieldData fieldData) {
        this.fieldData = fieldData;
    }

    public void setNeutralObjectsData(List<NeutralObjectData> neutralObjectData) {
        this.neutralObjectData = neutralObjectData;
    }

    public void setGameProgressData(GameProgressData gameProgressData) {
        this.gameProgressData = gameProgressData;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public void setChecksum(long checksum) {
        this.checksum = checksum;
    }

    public BaseData getBaseData() {
        return baseData;
    }

    public List<UnitData> getUnitsData() {
        return unitsData;
    }

    public FieldData getFieldData() {
        return fieldData;
    }

    public GameProgressData getGameProgressData() {
        return gameProgressData;
    }

    public List<NeutralObjectData> getNeutralObjectsData() {
        return neutralObjectData;
    }

    public int getVersion() {
        return version;
    }

    public long getChecksum() {
        return checksum;
    }


}
