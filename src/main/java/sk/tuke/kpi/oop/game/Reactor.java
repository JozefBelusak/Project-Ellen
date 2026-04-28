package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.actions.PerpetualReactorHeating;

import java.util.HashSet;
import java.util.Set;

public class Reactor extends AbstractActor implements Switchable, Repairable {
    private int temperature;
    private int damage;
    private Animation onAnimation;
    private Animation offAnimation;
    private Animation brokenAnimation;

    private Animation hotAnimation;
    private boolean state;
    private Set<EnergyConsumer> devices;
    private Animation extinguised;

   // boolean isExtinguished;
    private boolean isBroken;
    public Reactor() {

        offAnimation = new Animation("sprites/reactor.png");
        setAnimation(offAnimation);

        onAnimation = new Animation("sprites/reactor_on.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        hotAnimation = new Animation("sprites/reactor_hot.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        brokenAnimation = new Animation("sprites/reactor_broken.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        extinguised = new Animation("sprites/reactor_extinguished.png");

        temperature = 0;
        damage = 0;
        state = false;
        devices = new HashSet<>();
        //isExtinguished = false;
        isBroken = false;
    }
    public int getTemperature() {
        return temperature;
    }
    public int getDamage(){
        return damage;
    }

    @Override
    public void turnOff() {
        if(isBroken == false ) {
            state = false;
            setAnimation(offAnimation);
            updateDevicePower();
            //updateAnimations();
        }
    }
    @Override
    public void turnOn(){
        if(isBroken == false) {
            state = true;
            setAnimation(onAnimation);
            updateDevicePower();
            //updateAnimations();
        }
    }

    public void increaseTemperature(int increment) {
        if (increment < 0){
            return;
        }
        if(damage >= 100) {
            return;
        }
        if(!isOn()) {
            return;
        }

        int adjustedIncrement = increment;

        // 3320 = 33% and 4640 = 66%
        if (temperature >= 3320 && temperature <= 4640) {
            adjustedIncrement = (int) Math.ceil(adjustedIncrement * 1.5);
        }
        if(temperature > 4640 ) {
            adjustedIncrement = (int) Math.ceil((double)adjustedIncrement*2);
        }
        temperature += adjustedIncrement;
        if (temperature >= 2000) {
            damage = (int) Math.floor((temperature - 2000) / 40.0);
            damage = Math.min(damage, 100);
        }
        updateAnimations();
    }

    public void decreaseTemperature(int decrement) {
        if(damage >= 100) {
            return;
        }
        if(decrement < 0 ) {
            return;
        }
        if(!state) {
            return;
        }
        if(temperature <= 0) {
            return;
        }
        if(damage >= 50) {
            temperature -= (int)Math.ceil(decrement*0.5);
        } else {
            temperature -= decrement;
        }
        if(temperature < 0 ) {
            temperature = 0;
        }
        updateAnimations();
    }

    private void updateAnimations(){
        if(temperature < 4000 && state) {
            setAnimation(onAnimation);
        }
        if(temperature >= 4000 && temperature < 6000 && state) {
            //float frameDuration = calculateFrameDuration( 0.1f,temperature);
            setAnimation(hotAnimation);
        }
        if(temperature >= 6000) {
            setAnimation(brokenAnimation);
            state = false;
            isBroken = true;
            for(EnergyConsumer device : devices) {
                device.setPowered(false);
            }
        }
    }
    /*
    private float calculateFrameDuration(float baseFrameDuration, float temperature) {
        float adjustedFrameDuration = baseFrameDuration - (temperature - 4000) * 0.00002f;
        adjustedFrameDuration = Math.max(0.01f, adjustedFrameDuration);
        return adjustedFrameDuration;
    }
    */
    @Override
    public boolean repair(){
        if(damage <= 0 || damage >= 100) {
            return false;
        }
        if (damage > 0 && damage < 100) {
            int newDamage = Math.max(0, damage-50);
            int newTemp = calculateTemperatureFromDamage(newDamage);
            damage = newDamage;
            temperature = newTemp;
            updateAnimations();
        }
        return true;
    }
    private int calculateTemperatureFromDamage(int newDamage){
        int slope = 40;
        int intercept = 2000;

        return slope * newDamage + intercept;
    }

    public boolean extinguish() {
        if(damage < 100) {
            return false;
        }
        if(temperature >= 6000) {
            temperature = 4000;
            extinguised = new Animation("sprites/reactor_extinguished.png");
            setAnimation(extinguised);
        }
        return true;
    }

    @Override
    public boolean isOn() {
        if(state) {
           for (EnergyConsumer device : devices) {
               device.setPowered(state);
           }
        } else {
            for(EnergyConsumer device: devices) {
                device.setPowered(state);
            }
        }
        return state;
    }
    public void addDevice(EnergyConsumer device) {
        devices.add(device);
        device.setPowered(state);

    }
    public void removeDevice(EnergyConsumer device) {
        devices.remove(device);
        device.setPowered(!state);
    }
    private void updateDevicePower(){
        for(EnergyConsumer device : devices) {
            device.setPowered(state && damage < 100);
        }
    }

    @Override
    public void addedToScene(@NotNull Scene scene){
        super.addedToScene(scene);
        new PerpetualReactorHeating(1).scheduleFor(this);
    }
}
