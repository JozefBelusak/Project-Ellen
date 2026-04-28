package sk.tuke.kpi.oop.game.scenarios;


import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.*;
import sk.tuke.kpi.gamelib.actions.Action;
import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
//import sk.tuke.kpi.gamelib.map.MapTile;
//import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.Locker;
import sk.tuke.kpi.oop.game.Ventilator;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.controllers.KeeperController;
import sk.tuke.kpi.oop.game.controllers.MovableController;
import sk.tuke.kpi.oop.game.items.*;
import sk.tuke.kpi.oop.game.openables.Door;
import sk.tuke.kpi.oop.game.openables.LockedDoor;

//import java.lang.annotation.Repeatable;
//import java.util.Map;
//import java.util.concurrent.locks.Lock;

public class MissionImpossible implements SceneListener {

    private Disposable movableControllerDisposable;
    private Disposable keeperControllerDisposable;
    private Disposable stopEnergyDropping;

    public static class Factory implements ActorFactory {


        @Override
        public @Nullable Actor create(@Nullable String type, @Nullable String name) {

            switch (name) {
                case "energy":
                    return new Energy();
                case "ellen" :
                    return new Ripley();
                case "door":
                    return new LockedDoor(Door.Orientation.VERTICAL);
                case "access card":
                    return new AccessCard();
                case "locker":
                    return new Locker();
                case "ventilator":
                    return new Ventilator();
                default:
                    return null;
            }
        }
    }

    @Override
    public void sceneInitialized(@NotNull Scene scene) {
        SceneListener.super.sceneInitialized(scene);
       /* Collectible item1 = new Hammer();
        Collectible item2 = new Wrench();
        Collectible item3 = new FireExtinguisher();
        *///Collectible item4 = new AccessCard();

        Ripley ripley = scene.getFirstActorByType(Ripley.class);
       /* ripley.getBackpack().add(item1);
        ripley.getBackpack().add(item2);
        ripley.getBackpack().add(item3);
        *///ripley.getBackpack().add(item4);

        scene.getGame().pushActorContainer(ripley.getBackpack());

        MovableController<Ripley> movableController = new MovableController<>(ripley);
        KeeperController<Ripley> keeperController = new KeeperController<>(ripley);

        movableControllerDisposable = scene.getInput().registerListener(movableController);
        keeperControllerDisposable = scene.getInput().registerListener(keeperController);
        scene.follow(ripley);
        scene.getMessageBus().subscribe(Ventilator.VENTILATOR_REPAIRED ,ventilator -> {
            if(stopEnergyDropping != null) {
                stopEnergyDropping.dispose();
            }
        });
        ripley.getHealth().onFatigued(() -> handleRipleyDeath());


        scene.getMessageBus().subscribe(Door.DOOR_OPENED, door -> startContamination(scene, ripley));

        scene.getMessageBus().subscribe(Ripley.RIPLEY_DIED, deadRipley -> handleRipleyDeath() );
    }

    private void handleRipleyDeath() {
        if(movableControllerDisposable != null) {
            movableControllerDisposable.dispose();
        }
        if (keeperControllerDisposable != null) {
            keeperControllerDisposable.dispose();
        }

    }


    private void startContamination(Scene scene, Ripley ripley) {
        Action<Ripley> decreaseEnergy = new AbstractAction<>() {
            @Override
            public void execute(float deltaTime) {
                if(ripley != null && ripley.getHealth().getValue() > 0) {
                    ripley.getHealth().drain(1);
                    System.out.println(ripley.getHealth().getValue());
                } else {
                    setDone(true);
                }
            }
        };
        stopEnergyDropping = new Loop<>(decreaseEnergy).scheduleFor(ripley);
        scene.getMap();

    }

    @Override
    public void sceneUpdating(@NotNull Scene scene) {
        //Ripley ripley = new Ripley();
        SceneListener.super.sceneUpdating(scene);
        //ripley.showRipleyState();
    }
}
