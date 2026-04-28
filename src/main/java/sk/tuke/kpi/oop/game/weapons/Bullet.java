package sk.tuke.kpi.oop.game.weapons;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
//import sk.tuke.kpi.gamelib.World;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;
//import sk.tuke.kpi.gamelib.map.MapTile;
import sk.tuke.kpi.oop.game.Direction;

import sk.tuke.kpi.oop.game.characters.Alive;

import sk.tuke.kpi.oop.game.characters.Ripley;


public class Bullet extends AbstractActor implements Fireable {

    private final int speed;

    public Bullet() {
        setAnimation(new Animation("sprites/bullet.png"));
        speed = 4;
    }
    @Override
    public int getSpeed() {
        return speed;
    }

    @Override
    public void collidedWithWall() {
        Scene scene = getScene();

        scene.cancelActions(this);
        scene.removeActor(this);

    }

    public void act() {
        for (Actor actor : getScene()) {
            if ( !(actor instanceof Ripley) && actor instanceof Alive && actor.intersects(this)) {
                ((Alive) actor).getHealth().drain(15);
                getScene().removeActor(this);
            }
        }
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);

        new Loop<>(
            new Invoke<>(() -> act())
        ).scheduleFor(this);
    }

    @Override
    public void startedMoving(Direction direction) {
        if (direction == null) return;


        this.getAnimation().setRotation(direction.getAngle());
    }
}
