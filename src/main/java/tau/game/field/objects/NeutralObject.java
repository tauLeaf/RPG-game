package tau.game.field.objects;

public abstract class NeutralObject {
    //TODO: chest, resources, traps...
    /*
    Один тип нейтрального объекта (например, алтарь) по-разному влияет на разные типы юнитов (пехотинец
    получает +атаку, лучник – +дальность, маг – +ману). Разные алгоритмы взаимодействия инкапсулированы в
    стратегиях, которые выбираются в зависимости от типа юнита.
     */
    public abstract void applyDiscount();
    public abstract void assignDelivery();
    public abstract void applyEffect();
}
