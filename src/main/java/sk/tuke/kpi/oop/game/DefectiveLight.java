package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.actions.Loop;

import java.util.Random;

public class DefectiveLight extends Light implements Repairable{

    private boolean isBroken = true;

    private boolean stopBink = false;

    public DefectiveLight() {
        super();
    }

    public void blick() {
        if(stopBink) {
            return;
        }

        Random random = new Random();
        boolean randomState = random.nextBoolean();

        if (randomState) {
            toggle();
        }
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        new Loop<>(new Invoke<>(this::blick)).scheduleFor(this);
    }


    @Override
    public boolean repair() {
        if (!isBroken) return false;

        if(isOn() || !isOn()) {
            turnOn();
        }

        stopBink = true;
        isBroken = false;
        new ActionSequence<>(
            new Wait<>(10),
            new Invoke<>(() -> isBroken = true),
            new Invoke<>(() -> stopBink = false),
            new Loop<>(new Invoke<>(this::blick))
        ).scheduleFor(this);
        return true;
    }
}
