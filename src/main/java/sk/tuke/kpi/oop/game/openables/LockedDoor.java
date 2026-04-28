package sk.tuke.kpi.oop.game.openables;



public class LockedDoor extends Door {

    private boolean isLocked;
    public LockedDoor(Orientation orientation) {
        super(orientation);
        isLocked = true;
    }

    public void lock() {
        isLocked = true;
    }
    public void unlock() {
        isLocked = false;
    }
    public boolean isLocked() {
        return isLocked;
    }

    public void open() {
        if(isLocked) return;
        super.open();
    }
    public void close() {
        if(isLocked) return;
        super.close();
    }
}
