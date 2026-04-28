package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.graphics.Color;

public class PowerSwitch<T extends  Switchable> extends AbstractActor  {

    private T device;

    public PowerSwitch(T device){
        this.device = device;
        Animation animation = new Animation("sprites/switch.png");
        setAnimation(animation);
    }

    public T getDevice(){
        return device;
    }

    public void switchOn() {
        if(device!= null) {
            device.turnOn();
        }
    }

    public void switchOff() {
        if(device != null) {
            device.turnOff();
            getAnimation().setTint(Color.GRAY);
        }
    }


}
