package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.Player;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;




public class Helicopter extends AbstractActor {


    public Helicopter() {
        Animation heli = new Animation("sprites/heli.png", 64, 64, 0.1f);
        setAnimation(heli);
    }

    public void searchAndDestroy() {
        new Loop<>(new Invoke<>(this::getCloser)).scheduleFor(this);
    }

    public void getCloser() {
        Scene scene = getScene();
        Player player = (Player)scene.getFirstActorByName("Player");
        int x = player.getPosX();
        int y = player.getPosY();

        int xH = getPosX();
        int yH = getPosY();

        if(y > yH ) {
            setPosition(xH, ++yH);
        } else {
            setPosition(xH, --yH);
        }
        if(x > xH ) {
            setPosition(++xH, yH);
        } else {
            setPosition(--xH, yH);
        }
        if(intersects(player)) {
            int energy = player.getEnergy();
            int newEnergy = --energy;
            player.setEnergy(newEnergy);
        }
    }

}
