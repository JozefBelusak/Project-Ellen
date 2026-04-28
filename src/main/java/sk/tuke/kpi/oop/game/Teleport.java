package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.Player;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Teleport extends AbstractActor {
    private Teleport destination = null;
    private final Animation animation;
    private Player blockedPlayer = null;
    public Teleport() {
        animation = new Animation("sprites/lift.png");
        setAnimation(animation);
    }
    public Teleport(Teleport destination) {
        this.destination = destination;
        animation = new Animation("sprites/lift.png");
        setAnimation(animation);
    }
    public Teleport getDestination() {
        return destination;
    }

    public void setDestination (Teleport destination) {
        if(this != destination) {
            this.destination = destination;
        }
    }
    public void teleportPlayer(Player player) {
        if (player == null) return;

        blockedPlayer = player;
        int centerX = getPosX() + getWidth() / 2 - player.getWidth() / 2;
        int centerY = getPosY() + getHeight() / 2 - player.getHeight() / 2;
        player.setPosition(centerX, centerY);
    }
    private boolean isPlayerCenterInside(@NotNull Actor actor) {
        int playerCenterX = actor.getPosX() + actor.getWidth() / 2;
        int playerCenterY = actor.getPosY() + actor.getHeight() / 2;
        boolean isCenterXInside = playerCenterX >= getPosX() && playerCenterX < (getPosX() + getWidth());
        boolean isCenterYInside = playerCenterY >= getPosY() && playerCenterY < (getPosY() + getHeight());

        return isCenterXInside && isCenterYInside;
    }
    private void processTeleportation() {
        if (destination == null) return;

        getScene().getActors().stream()
            .filter(Player.class::isInstance)
            .map(Player.class::cast)
            .forEach(this::handlePlayerTeleportation);
    }
    private void handlePlayerTeleportation(Player player) {
        if (isPlayerCenterInside(player)) {
            if (blockedPlayer != player) {
                destination.teleportPlayer(player);
            }
        } else if (blockedPlayer == player) {
            blockedPlayer = null;
        }
    }
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        new Loop<>(new Invoke<>(this::processTeleportation)).scheduleFor(this);
    }
}
