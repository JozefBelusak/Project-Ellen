package sk.tuke.kpi.oop.game.controllers;

import sk.tuke.kpi.gamelib.Input;
import sk.tuke.kpi.gamelib.KeyboardListener;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.actions.Drop;
import sk.tuke.kpi.oop.game.actions.Shift;
import sk.tuke.kpi.oop.game.actions.Take;
import sk.tuke.kpi.oop.game.actions.Use;
import sk.tuke.kpi.oop.game.items.Collectible;
import sk.tuke.kpi.oop.game.items.Usable;

public class KeeperController<A extends Keeper> implements KeyboardListener {
    private A keeper;

    public KeeperController(A keeper) {
        this.keeper = keeper;
    }

    @Override
    public void keyPressed(Input.Key key) {
        switch (key) {
            case ENTER:
                new Take<>().scheduleFor(keeper);
                break;
            case BACKSPACE:
                new Drop<>().scheduleFor(keeper);
                break;
            case S:
                new Shift<>().scheduleFor(keeper);
                break;
            case U:
                scheduleUseAction();
                break;
            case B:
                useTopItemFromBackpack();
                //System.out.println("Using item");
                break;
            default:
                break;
        }
    }
    private void scheduleUseAction() {
        try {
            // Assuming that Keeper is an Actor, and the scene is non-null.
            keeper.getScene().getActors().stream()
                // Filter for usable items that intersect with the keeper.
                .filter(actor -> actor instanceof Usable<?> && keeper.intersects(actor))
                // Cast to Usable<?> since we checked instanceof Usable<?> already.
                .findFirst()
                // If an item is found, schedule a Use action for that item.
                .ifPresent(actor -> {
                    try {
                        new Use<>((Usable<?>) actor).scheduleForIntersectingWith(keeper);
                    } catch (Exception e) {
                        System.err.println("Error scheduling Use action: " + e.getMessage());
                        e.printStackTrace();
                    }
                });
        } catch (Exception e) {
            System.err.println("Error in scheduleUseAction: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void useTopItemFromBackpack() {
        if(keeper.getBackpack().getCapacity() == 0) {
            return;
        }

        Collectible item = keeper.getBackpack().peek();

        if(item instanceof Usable) {
            Usable<?> itemUsable = (Usable<?>) item;
            new Use<>(itemUsable).scheduleForIntersectingWith(keeper);
        }
    }

}
