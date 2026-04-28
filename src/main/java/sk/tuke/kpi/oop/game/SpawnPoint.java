package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Disposable;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.behaviours.RandomlyMoving;
import sk.tuke.kpi.oop.game.characters.Alien;
import sk.tuke.kpi.oop.game.characters.Ripley;

public class SpawnPoint extends AbstractActor {
    private int maxAliens;
    private Disposable spawnAction;

    public SpawnPoint(int maxAliens) {
        this.maxAliens = maxAliens;
        setAnimation(new Animation("sprites/spawn.png", 32, 32));
    }

    public int getMaxAliens() {
        return maxAliens;
    }

    public void setMaxAliens(int maxAliens) {
        this.maxAliens = maxAliens;
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        new Invoke<>(this::spawnAliens).scheduleFor(this);
    }

    private void spawnAliens() {
        if(maxAliens <= 0) {
            spawnAction.dispose();
            return;
        }

        Scene scene = getScene();
        if(scene == null) return;

        Ripley ripley = scene.getFirstActorByType(Ripley.class);
        if(ripley == null) return;

        double distance = Math.sqrt(Math.pow(this.getPosX() - ripley.getPosX(), 2) + Math.pow(this.getPosY() - ripley.getPosY(), 2));
        System.out.println(distance);

        if(distance <= 50) {
            getScene().addActor(new Alien(new RandomlyMoving()), getPosX(), getPosY());
            maxAliens--;
        }
        float SPAWN_INTERVAL = 3.0F;
        spawnAction = new Wait<>(SPAWN_INTERVAL).scheduleFor(this);
        spawnAction = new Invoke<>(this::spawnAliens).scheduleFor(this);
    }
}
