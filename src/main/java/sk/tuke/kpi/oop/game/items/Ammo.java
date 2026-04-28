package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.characters.Armed;
//import sk.tuke.kpi.oop.game.characters.Ripley;

import java.util.Objects;

public class Ammo extends AbstractActor implements Usable<Armed>, Collectible{

    public Ammo() {
        Animation animation = new Animation("sprites/ammo.png");
        setAnimation(animation);
    }

    @Override
    public void useWith(Armed actor) {
        if(actor == null || actor.getFirearm().getAmmo() >= actor.getFirearm().getMaxAmmo()) {
            return;
        }
        actor.getFirearm().reload(10);
        Objects.requireNonNull(getScene()).removeActor(this);

    }

    @Override
    public Class<Armed> getUsingActorClass() {
        return Armed.class;
    }

}
