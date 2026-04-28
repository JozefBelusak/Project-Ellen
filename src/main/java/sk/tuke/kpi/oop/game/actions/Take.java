package sk.tuke.kpi.oop.game.actions;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.items.Collectible;

public class Take <A extends Keeper> extends AbstractAction<A> {

    public Take() {
        //can be empty
    }

    @Override
    public void execute(float deltaTime) {
        if(getActor() == null) {
            setDone(true);
            return;
        }
        for(Actor actor : getActor().getScene().getActors()) {
            if (actor instanceof Collectible && getActor().intersects(actor)) {
                Collectible collectible = (Collectible) actor;
                try {
                    getActor().getBackpack().add(collectible);
                } catch (IllegalStateException ex) {
                    getActor().getScene().getGame().getOverlay().drawText(ex.getMessage(), 50, 50).showFor(2);
                    return;
                }
                getActor().getScene().removeActor(collectible);
                setDone(true);
                return;
            }
        }
        setDone(true);
    }
}
