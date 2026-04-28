package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.openables.LockedDoor;

public class AccessCard extends AbstractActor implements Usable<LockedDoor>, Collectible  {

    public AccessCard(){
        Animation accessCard = new Animation("sprites/key.png");
        setAnimation(accessCard);
    }

    @Override
    public void useWith(LockedDoor actor) {
        /*if(actor == null) return;

        if(actor.isLocked()) {
            actor.unlock();
        } else {
            actor.lock();
        }*/
        if(actor != null && actor.isLocked()) {
            actor.unlock();
        }
    }

    @Override
    public Class<LockedDoor> getUsingActorClass() {
        return LockedDoor.class;
    }
}
