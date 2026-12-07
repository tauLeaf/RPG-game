# RPG-игра
Это простая RPG-игра, созданная в качестве лабораторной работы. Игровой процесс
представляет собой пошаговые бои между юнитами на поле. Юнитов можно произвольно размещать
и удалять.

## Выбор порождающего паттерна
Было решено реализовать паттерн **Фабричный метод** с созданием класса-фабрики на каждый
конкретный юнит для максимального соблюдения принципа Opec/Closed Principle из SOLID.
В проекте не встречаются ситуации когда нужно создавать связанные семейства объектов,
поэтому паттерн Абстрактная фабрика здесь не подходит.

В реализации есть базовый фабричный класс UnitFactory с абстрактным методом createUnit.
От этого класса наследуются классы с конкретными реализациями фабричного метода
(SwordsmanFactory, ChariotFactory, ...). Промежуточные классы-фабрики InfantryFactory,
RangedFactory, CavalryFactory не реализованы, т.к. в данном проекте внутри
этих классов нет никакой логики (поля или методы).



класс TileField реализует требование к TerrainMap (матрица клеток + доступ по координатам)

## Описание команд, добавленных в лабораторной №3

create unitType at x,y -- create free unit at x,y:
  unitType -- swordsman, ironclad, crossbowman, scout, chariot, horseman
  x -- 0 <= x < field.width
  y -- 0 <= y < field.height

attack unit <id> target id -- idUnit attacks targetUnit:
  id -- integer

build buildingType at x,y -- build a building in x,y
  buildingType -- barracks, trainingCamp
  x -- 0 <= x < field.width
  y -- 0 <= y < field.height

collect unit id from x,y -- take resource from tile in x,y
  id -- integer
  x -- 0 <= x < field.width
  y -- 0 <= y < field.height

heal unit id -- heal unit itself
  id -- integer

move unit id to direction -- unit moves to directions while he have speed
  id -- integer
  direction -- up, down, left, right

produce unitType at x,y -- create unit and spends resource at x,y
  unitType -- swordsman, ironclad, crossbowman, scout, chariot, horseman
  x -- 0 <= x < field.width
  y -- 0 <= y < field.height

research -- base conducts research and increase researchLevel by 1

help -- give information about all commands

distribute act amount -- store resource in or out base storage
  act -- put, pull
  amount -- integer

stats infoType -- print info about units, building, resources or all in one
  infoType -- <empty>, units, buildings, resources