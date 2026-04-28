package sk.tuke.kpi.oop.game.actions;

import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.actions.Action;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
//import sk.tuke.kpi.oop.game.weapons.Bullet;

import java.util.Objects;
import java.util.Random;


public class Move<A extends Movable> implements Action<A>{

    private Direction direction;
    private float duration;
    //private float elapsedTime;
    private boolean isDone;
    private boolean isFirst;
    private A actor;


    public Move(Direction direction, float duration) {
        this.direction = direction;
        this.duration = duration;
        isDone = false;
        isFirst = true;
    }
    public Move(Direction direction) {
        this(direction, 0);
    }


    @Override
    public @Nullable A getActor() {
        return actor;
    }

    @Override
    public void setActor(@Nullable A actor) {
        this.actor = actor;
    }

    @Override
    public boolean isDone() {
        return isDone;
    }

    @Override
    public void execute(float deltaTime) {
        if(isDone|| actor == null) {
            return;
        }
        if(isFirst) {
            isFirst = false;
            actor.startedMoving(direction);
        }
        duration -=deltaTime;
        if(duration>= 1e-5) {
            moveActor();
            checkForWallCollision();
        } else {
            stop();
        }
    }

    private void moveActor() {
        actor.setPosition(actor.getPosX() + direction.getDx() * actor.getSpeed(),
            actor.getPosY() + direction.getDy() * actor.getSpeed());
    }
    private void checkForWallCollision() {
        if(Objects.requireNonNull(actor.getScene()).getMap().intersectsWithWall(actor)) {

            actor.collidedWithWall();

            if (actor == null) return;

            actor.setPosition(actor.getPosX() - direction.getDx() * actor.getSpeed(),
                actor.getPosY() - direction.getDy() * actor.getSpeed());
            // Stop further movement
            stop();
        }
    }

    public void stop() {
        isDone = true;
        if(actor != null ) {
            actor.stoppedMoving();
        }
    }

    @Override
    public void reset() {
        isDone = false;
        duration = 0;
        isFirst = true;
        if(actor != null) {
            actor.stoppedMoving();
        }

    }

    public void randomMove() {
        Random random = new Random();
        int pick = random.nextInt(Direction.values().length);
        direction = Direction.values()[pick];
    }

}
