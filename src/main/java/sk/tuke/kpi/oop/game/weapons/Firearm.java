package sk.tuke.kpi.oop.game.weapons;

//import sk.tuke.kpi.oop.game.Direction;

public abstract class Firearm {

    private int ammo;
    private final int maxAmmo;

    public Firearm(int ammo, int maxAmmo) {
        this.ammo = ammo;
        this.maxAmmo = maxAmmo;
    }

    public Firearm(int ammo) {
        this(ammo, ammo);
    }

    public int getAmmo() {
        return this.ammo;
    }

    public int getMaxAmmo() {
        return this.maxAmmo;
    }

    public void reload (int newAmmo) {
        this.ammo += newAmmo;
        if(this.ammo > this.maxAmmo) {
            this.ammo = this.maxAmmo;
        }
    }

    public Fireable fire() {
        if(ammo > 0) {
            ammo--;
            return createBullet();
        } else {
            return null;
        }
    }

    protected abstract Fireable createBullet();


}
