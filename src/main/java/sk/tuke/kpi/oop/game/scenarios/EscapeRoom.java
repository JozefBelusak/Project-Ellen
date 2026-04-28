package sk.tuke.kpi.oop.game.scenarios;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.*;

import sk.tuke.kpi.oop.game.behaviours.RandomlyMoving;
import sk.tuke.kpi.oop.game.characters.Alien;
import sk.tuke.kpi.oop.game.characters.MotherAlien;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.controllers.KeeperController;
import sk.tuke.kpi.oop.game.controllers.MovableController;
import sk.tuke.kpi.oop.game.controllers.ShooterController;
import sk.tuke.kpi.oop.game.items.*;
import sk.tuke.kpi.oop.game.openables.Door;


public class EscapeRoom implements SceneListener {
    private Disposable movableControllerDisposable;
    private Disposable keeperControllerDisposable;
    private Disposable shooterControllerDisposable;

    public static class Factory implements ActorFactory {


        @Override
        public @Nullable Actor create(@Nullable String type, @Nullable String name) {
            if (name == null) return null;

            switch (name) {
                case "ellen":
                    return new Ripley();
                case "energy":
                    return new Energy();
                case "ammo":
                    return new Ammo();
                case "alien":
                    return new Alien(new RandomlyMoving());

                case "alien mother":
                    return new MotherAlien(null);
                default:
                    if (name.contains("door")) {
                        return type.equals("vertical") ? new Door(Door.Orientation.VERTICAL) : new Door(Door.Orientation.HORIZONTAL);
                    }
                    return null;
            }
        }
    }

    public void sceneInitialized(@NotNull Scene scene) {
        SceneListener.super.sceneInitialized(scene);
        Collectible item1 = new Hammer();
        Collectible item2 = new Wrench();
        Collectible item3 = new FireExtinguisher();

        Ripley ripley = scene.getFirstActorByType(Ripley.class);
        ripley.getBackpack().add(item1);
        ripley.getBackpack().add(item2);
        ripley.getBackpack().add(item3);
        scene.getGame().pushActorContainer(ripley.getBackpack());


        MovableController<Ripley> movableController = new MovableController<>(ripley);
        KeeperController<Ripley> keeperController = new KeeperController<>(ripley);
        ShooterController<Ripley> shooterController = new ShooterController<>(ripley);

        movableControllerDisposable = scene.getInput().registerListener(movableController);
        keeperControllerDisposable = scene.getInput().registerListener(keeperController);
        shooterControllerDisposable = scene.getInput().registerListener(shooterController);



        scene.follow(ripley);
        scene.getMessageBus().subscribe(Door.DOOR_OPENED, door -> {
            if ("exit door".equals(door.getName())) {
                scene.getGame().getOverlay().drawText("Well done!", 100, 100).showFor(2.0f);
                scene.getGame().stop();
            }
        });

        scene.getMessageBus().subscribe(Ripley.RIPLEY_DIED, deadRipley -> handleRipleyDeath() );
    }

    private void handleRipleyDeath() {
        if(movableControllerDisposable != null) {
            movableControllerDisposable.dispose();
        }
        if (keeperControllerDisposable != null) {
            keeperControllerDisposable.dispose();
        }
        if(shooterControllerDisposable != null) {
            keeperControllerDisposable.dispose();
        }

    }



    @Override
    public void sceneUpdating(@NotNull Scene scene) {
        SceneListener.super.sceneUpdating(scene);
    }


    @Override
    public void sceneCreated(Scene scene) {
        SceneListener.super.sceneCreated(scene);

    }

}
