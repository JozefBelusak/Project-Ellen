package sk.tuke.kpi.oop.game.actions;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Disposable;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
//import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.items.Usable;


public class Use<T extends Actor> extends AbstractAction<T> {

    private Usable<T>usable;

    public Use(Usable<T> usable) {
        this.usable = usable;
    }
    public void execute(float deltaTime) {
        if(usable != null && getActor() != null) {
            usable.useWith(getActor());
        }
        setDone(true);
    }
/*
    @Override
    public @NotNull Disposable scheduleFor(@NotNull T actor) {
        // This method should now accept a generic type T
        return super.scheduleFor(actor);
    }*/

    @Override
    public @NotNull Disposable scheduleOn(@NotNull Scene scene) {
        return super.scheduleOn(scene);
    }
    public Disposable scheduleForIntersectingWith(Actor mediatingActor) {
        Scene scene = mediatingActor.getScene();
        if (scene == null) return null;
        Class<T> usingActorClass = usable.getUsingActorClass();  // `usable` je spominana clenska premenna

        for (Actor actor : scene.getActors()) {
            if (mediatingActor.intersects(actor) && usingActorClass.isInstance(actor)) {
                return this.scheduleFor(usingActorClass.cast(actor)); // naplanovanie akcie v pripade, ze sa nasiel vhodny akter
            }
        }
        return null;
    }



}
