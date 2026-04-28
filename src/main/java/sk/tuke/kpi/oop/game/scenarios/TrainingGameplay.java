package sk.tuke.kpi.oop.game.scenarios;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;

import sk.tuke.kpi.gamelib.framework.Scenario;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.items.*;


public class TrainingGameplay extends Scenario {

    @Override
    public void setupPlay(@NotNull Scene scene){

        Ripley ripley = new Ripley();

        Collectible item1 = new Hammer();
        Collectible item2 = new Wrench();
        Collectible item3 = new FireExtinguisher();


        ripley.getBackpack().add(item1);
        ripley.getBackpack().add(item2);
        ripley.getBackpack().add(item3);

        scene.getGame().pushActorContainer(ripley.getBackpack());


    }
}
