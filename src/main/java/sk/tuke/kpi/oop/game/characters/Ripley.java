package sk.tuke.kpi.oop.game.characters;

//import sk.tuke.kpi.gamelib.GameApplication;
//import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.messages.Topic;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.items.Backpack;
import sk.tuke.kpi.oop.game.items.Collectible;
import sk.tuke.kpi.oop.game.weapons.Firearm;
import sk.tuke.kpi.oop.game.weapons.Gun;

public class Ripley extends AbstractActor implements Movable, Keeper, Alive, Armed {
    private  Animation animation;
    private int ammo;
    private Backpack backpack;
    private Health health;

    private Firearm firearm;
    public static final Topic<Ripley> RIPLEY_DIED = Topic.create("Ripley died", Ripley.class);

    public Ripley() {
        super("Ellen");
        animation = new Animation("sprites/player.png", 32, 32,0.1f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(animation);
        ammo = 0;
        backpack = new Backpack("Ripley's backpack", 10);
        health = new Health(100, 200);
        firearm = new Gun(10, 30);

        health.onFatigued( () -> {
            Animation dead = new Animation("sprites/player_die.png", 32, 32, 0.1f, Animation.PlayMode.ONCE);
            setAnimation(dead);
            getScene().getMessageBus().publish(RIPLEY_DIED, this);
            getScene().cancelActions(this);
        });

    }

    public void add(Collectible item) {
        backpack.add(item);
    }

    public void remove(Collectible item) {
        backpack.remove(item);
    }

    public Backpack getBackpack(){
        return backpack;
    }


    public int getAmmo() {
        return ammo;
    }
    public void setAmmo(int ammo) {
        this.ammo = ammo;
    }

    @Override
    public int getSpeed() {
        return 2;
    }



    @Override
    public void startedMoving(Direction direction) {
        Movable.super.startedMoving(direction);
        animation.setRotation(direction.getAngle());
        animation.play();

    }

    @Override
    public void stoppedMoving() {
        Movable.super.stoppedMoving();
        animation.stop();
    }

    @Override
    public Health getHealth() {
        return health;
    }

    public Firearm getFirearm() {
        return firearm;
    }

    @Override
    public void setFirearm(Firearm firearm) {
        this.firearm = firearm;
    }
}
