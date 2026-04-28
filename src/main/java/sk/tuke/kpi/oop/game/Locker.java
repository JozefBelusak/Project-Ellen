package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.items.Hammer;
import sk.tuke.kpi.oop.game.items.Usable;

public class Locker extends AbstractActor implements Usable<Locker> {

    private boolean hasBeenUsed;

    public Locker() {
        Animation locker = new Animation("sprites/locker.png");
        setAnimation(locker);
        hasBeenUsed = false;
    }


    @Override
    public void useWith(Locker actor) {
        if(!hasBeenUsed) {
            hasBeenUsed = true;
            Scene scene = getScene();
            if(scene != null) {
                Hammer hammer = new Hammer();
                scene.addActor(hammer, this.getPosX(), this.getPosY());
            }
        }

    }

    @Override
    public Class<Locker> getUsingActorClass() {
        return Locker.class;
    }
}
