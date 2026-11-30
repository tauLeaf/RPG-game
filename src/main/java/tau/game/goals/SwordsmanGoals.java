package tau.game.goals;

import tau.game.field.GameController;

public class SwordsmanGoals extends Goals {

    public SwordsmanGoals(GameController field) {
        this.field = field;
    }
    @Override
    public void decideWhatToDo() {
//        if (isEnemyNear()) {
//            attackEnemy();
//        }
//        else {
//
//        }
    }

    public boolean isEnemyNear() {
        int x = unit.getX();
        int y = unit.getY();

        return false;
    }


}