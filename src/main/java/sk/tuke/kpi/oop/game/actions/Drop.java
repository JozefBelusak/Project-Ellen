package sk.tuke.kpi.oop.game.actions;

import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.items.Collectible;

public class Drop <A extends Keeper> extends AbstractAction<A> {
    @Override
    public void execute(float deltaTime) {
        if(getActor() == null || getActor().getScene() == null) {
            setDone(true);
            return;
        }

        Collectible item = getActor().getBackpack().peek();

        if(item != null ){
            getActor().getBackpack().remove(item);

            int cenX = getActor().getPosX() + getActor().getWidth() / 2 - item.getWidth()/2;
            int cenY = getActor().getPosY() + getActor().getWidth() / 2 - item.getWidth()/2;

            getActor().getScene().addActor(item, cenX, cenY);
        }
        setDone(true);
    }
}
