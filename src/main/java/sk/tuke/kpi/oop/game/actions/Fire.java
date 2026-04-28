package sk.tuke.kpi.oop.game.actions;

import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.characters.Armed;
import sk.tuke.kpi.oop.game.weapons.Fireable;

public class Fire <A extends Armed> extends AbstractAction<A> {
    @Override
    public void execute(float deltaTime) {
        if(getActor() == null || getActor().getFirearm() == null) {
            setDone(true);
            return;
        }
        Fireable bullet = getActor().getFirearm().fire();

        if(bullet != null ) {
            getActor().getScene().addActor(bullet, getActor().getPosX(), getActor().getPosY());
            new Move<>(Direction.fromAngle(getActor().getAnimation().getRotation() ), Float.MAX_VALUE).scheduleFor(bullet);

        }
        setDone(true);
    }
}
