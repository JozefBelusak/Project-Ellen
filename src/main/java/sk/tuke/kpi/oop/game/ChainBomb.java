package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
public class ChainBomb extends TimeBomb {
    public ChainBomb (float time) {
        super(time);
    }

    @Override
    public void explosion() {
        super.explosion();

        if(getScene() == null) {
            return;
        }

        float explosionRadiusSquared = 3364;

        for (Actor actor : getScene().getActors()) {
            if(actor instanceof ChainBomb && actor != this && !((ChainBomb) actor).isActivated()) {
                float distanceSquared = calculateDistanceSquared(this, (ChainBomb) actor);


                if (distanceSquared <= explosionRadiusSquared) {
                    ((ChainBomb) actor).activate();
                }
            }
        }

    }

    private float calculateDistanceSquared(@NotNull ChainBomb bomb1, @NotNull ChainBomb bomb2) {
        float deltaX = bomb1.getPosX() - bomb2.getPosX();
        float deltaY = bomb1.getPosY() - bomb2.getPosY();

        return deltaX * deltaX + deltaY * deltaY;
    }

}
