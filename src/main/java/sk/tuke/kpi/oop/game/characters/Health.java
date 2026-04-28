package sk.tuke.kpi.oop.game.characters;

import sk.tuke.kpi.gamelib.framework.AbstractActor;

import java.util.ArrayList;
import java.util.List;

public class Health extends AbstractActor {

    private int currentHealth;
    private int maxHealth;
    private List<FatigueEffect> fatigueEffectList;
    private boolean isAlreadyFatigued;

    public interface FatigueEffect {
        void apply();
    }

    public Health(int initialHealth, int maxHealth){
        this.currentHealth = initialHealth;
        this.maxHealth = maxHealth;
        this.fatigueEffectList = new ArrayList<>();
        this.isAlreadyFatigued = false;
    }

    public Health(int health) {
        this(health, health);
    }

    public int getValue(){
        return currentHealth;
    }

    public void refill(int amount) {
        this.currentHealth += amount;
        if(this.currentHealth > this.maxHealth) {
            this.currentHealth = this.maxHealth;
        }
    }

    public void restore() {
        this.currentHealth = this.maxHealth;
    }

    public void drain(int amount) {
        if (this.currentHealth > 0) {
            this.currentHealth -= amount;
            if (this.currentHealth < 0) {
                this.currentHealth = 0;
            }
            checkAndApplyFatigue();
        }
    }


    public void exhaust() {
        if (this.currentHealth > 0) {
            this.currentHealth = 0;
            checkAndApplyFatigue();
        }
    }

    public void onFatigued(FatigueEffect effect) {
        if(effect != null) {
            fatigueEffectList.add(effect);
        }
    }

    private void checkAndApplyFatigue() {
        if(currentHealth == 0 && !isAlreadyFatigued) {
            isAlreadyFatigued = true;
            for(FatigueEffect effect : fatigueEffectList) {
                effect.apply();
            }
        }
    }

}
