package sk.tuke.kpi.oop.game.characters;

//import org.jetbrains.annotations.NotNull;
//import sk.tuke.kpi.gamelib.Actor;
//import sk.tuke.kpi.gamelib.Scene;
import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;
//import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.behaviours.Behaviour;

import java.util.Objects;

//import java.util.List;

public class Alien extends AbstractActor implements Movable, Alive, Enemy {

    private Health health;
    private Behaviour<? super Alien> behaviour;


    public Alien(int initialHealth , Behaviour<? super Alien> behaviour) {
        this.behaviour = behaviour;

        Animation alien = new Animation("sprites/alien.png", 32,32, 0.1F);
        health = new Health(initialHealth);
        setAnimation(alien);

        health.onFatigued( () -> {
            alien.stop();
            Objects.requireNonNull(getScene()).removeActor(this);
        });
    }
    public Alien(Behaviour<? super Alien> behaviour) {
        this.behaviour = behaviour;

        Animation alien = new Animation("sprites/alien.png", 32,32, 0.1F);
        health = new Health(30);
        setAnimation(alien);

        health.onFatigued( () -> {
            alien.stop();
            Objects.requireNonNull(getScene()).removeActor(this);
        });
    }
    public Alien() {
        Animation alien = new Animation("sprites/alien.png", 32,32, 0.1F);
        health = new Health(30);
        setAnimation(alien);

        health.onFatigued( () -> {
            alien.stop();
            Objects.requireNonNull(getScene()).removeActor(this);
        });
    }

    private void hit(){
        for (Actor actor : Objects.requireNonNull(getScene())) {
            if ( !(actor instanceof Enemy) && actor instanceof Alive && actor.intersects(this)) {
                ((Alive) actor).getHealth().drain(2);
            }
        }
    }

    @Override
    public int getSpeed() {
        return 1;
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        if(this.behaviour!= null) {
            this.behaviour.setUp(this);
        }
        new Loop<>(
            new Invoke<>(this::hit)
        ).scheduleFor(this);
    }

    @Override
    public Health getHealth() {
        return health;
    }

}
