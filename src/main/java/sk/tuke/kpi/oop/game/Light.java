package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;


public class Light extends AbstractActor implements Switchable, EnergyConsumer {

    private boolean state;
    private boolean electricityFlow;



    public Light() {
        Animation animationOn = new Animation("sprites/light_on.png");
        setAnimation(animationOn);
        Animation animationOff = new Animation("sprites/light_off.png");
        setAnimation(animationOff);
        state = false;
        electricityFlow = false;

    }

    public void toggle() {
        state = !state;
        updateAnimation();
    }

    @Override
    public void turnOn() {
        state = true;
        updateAnimation();
    }

    @Override
    public void turnOff() {
        state = false;
        updateAnimation();
    }

    public void updateAnimation() {
        if(electricityFlow && state){
            Animation animationOn = new Animation("sprites/light_on.png");
            setAnimation(animationOn);
        } else {
            Animation animationOff = new Animation("sprites/light_off.png");
            setAnimation(animationOff);
        }
    }

    public boolean isOn() {
        return state;
    }

    public boolean isElectricityFlow() {
        return electricityFlow;
    }


    @Override
    public void setPowered(boolean electricityFlow) {
        this.electricityFlow = electricityFlow;
        updateAnimation();
    }


}
