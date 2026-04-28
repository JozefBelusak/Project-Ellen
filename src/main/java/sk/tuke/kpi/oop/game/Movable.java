package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Actor;

public interface Movable extends Actor {

    int getSpeed();

    // nepovinne implementovat, v podstate maju prazdne telo nemusime ich znova pisat
    default void startedMoving(Direction direction) {}
    default void stoppedMoving() {}
    default void collidedWithWall() {}


}
