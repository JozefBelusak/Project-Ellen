package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Cooler extends AbstractActor implements Switchable {
    private Reactor reactor;
    private boolean state;

    private Animation fanAnimation;

    public Cooler( Reactor reactor) {
        this.reactor = reactor;
        state = false;
        fanAnimation = new Animation("sprites/fan.png", 32,32,0.2f);
        fanAnimation.stop();
        setAnimation(fanAnimation);

    }

    public void coolReactor() {
        if(reactor == null) {
            return;
        }
        if(isOn() && reactor.getTemperature() >= 0 ) {
            this.reactor.decreaseTemperature(1);
        }
    }

    @Override
    public void turnOn() {
        state = true;
        fanAnimation.play();
    }
    @Override
    public void turnOff() {
        state = false;
        fanAnimation.stop();
    }

    @Override
    public boolean isOn() {
        return state;
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        new Loop<>(new Invoke<>(this::coolReactor)).scheduleFor(this);

    }
}

