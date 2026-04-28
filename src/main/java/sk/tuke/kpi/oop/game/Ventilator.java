package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.messages.Topic;
//import sk.tuke.kpi.oop.game.characters.Ripley;

public class Ventilator extends AbstractActor implements Repairable {


    private boolean isRepaired;
    public static final Topic<Ventilator> VENTILATOR_REPAIRED = Topic.create("Ventilator repaired", Ventilator.class);

    public Ventilator() {
        Animation ventilator = new Animation("sprites/ventilator.png", 32, 32, 0.1f);
        setAnimation(ventilator);
        getAnimation().stop();
        isRepaired = false;
    }

    @Override
    public boolean repair() {
        if(!isRepaired) {
            getAnimation().play();
            isRepaired = true;
            getScene().getMessageBus().publish(VENTILATOR_REPAIRED, this);
        }
        return isRepaired;
    }


}
