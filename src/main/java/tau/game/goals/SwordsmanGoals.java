package tau.game.goals;

import tau.game.GameMediator;

public class SwordsmanGoals extends Goals {

    public SwordsmanGoals(GameMediator field) {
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