package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.actions.When;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class TimeBomb extends AbstractActor {

    private final float fuse;
    private boolean state;
    private final Animation activatedBomb;
    //private boolean willExplode;

    public TimeBomb(float time) {
        fuse = time;
        state = false;
        //willExplode = false;
        Animation bomb = new Animation("sprites/bomb.png");
        setAnimation(bomb);
        activatedBomb = new Animation("sprites/bomb_activated.png", 16,16);
    }

    public boolean isActivated() {
        return state;
    }
    public void activate() {
        if(state) {
            return;
        }
        state = true;
        setAnimation(activatedBomb);
        new ActionSequence<>(
            new Wait<>(fuse),
           // new Invoke<>(()-> willExplode = true ),
            new Invoke<>(this::explosion)
        ).scheduleFor(this);
    }

    public void explosion() {
        Animation explosion = new Animation("sprites/small_explosion.png", 16, 16, 0.2f, Animation.PlayMode.ONCE);
        setAnimation(explosion);
        Scene scene = getScene();
        new When<>(
            ()->explosion.getCurrentFrameIndex() == explosion.getFrameCount() - 1,
            new Invoke<>(() -> {
                assert scene != null;
                scene.removeActor(this);
            })
        ).scheduleFor(this);
    }
}
