package sk.tuke.kpi.oop.game.openables;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
//import sk.tuke.kpi.gamelib.World;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.map.MapTile;
import sk.tuke.kpi.gamelib.map.SceneMap;
import sk.tuke.kpi.gamelib.messages.Topic;
import sk.tuke.kpi.oop.game.items.Usable;

//import java.util.Map;

public class Door extends AbstractActor implements Openable, Usable<Actor>  {

    private boolean isOpen;
    private Orientation orientation;
    private Animation open;
    private Animation closed;
    //topic
    public static final Topic<Door> DOOR_OPENED = Topic.create("door opened", Door.class);
    public static final Topic<Door> DOOR_CLOSED = Topic.create("door closed", Door.class);
    public enum Orientation {VERTICAL, HORIZONTAL};


    public Door(Orientation orientation) {
        this("Door", orientation);
    }

    public Door(String name, Orientation orientation) {
        super(name);
        this.orientation = orientation;

        //orientation check
        isOpen = false;
        if(orientation == Orientation.VERTICAL) {
            open = new Animation("sprites/vdoor.png", 16, 32, 0.1f, Animation.PlayMode.ONCE);
            closed = new Animation("sprites/vdoor.png", 16, 32, 0.1f, Animation.PlayMode.ONCE_REVERSED);
        } else {
            open = new Animation("sprites/hdoor.png", 32, 16, 0.1f, Animation.PlayMode.ONCE);
            closed = new Animation("sprites/hdoor.png", 32, 16, 0.1f, Animation.PlayMode.ONCE_REVERSED);
        }
        setAnimation(closed);
        //updateTiles(MapTile.Type.WALL);

    }
    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        SceneMap map = scene.getMap();
        if(!isOpen){
            updateTiles(map, MapTile.Type.WALL);
        } else {
            updateTiles(map, MapTile.Type.CLEAR);
        }
    }

    private void updateTiles(SceneMap map,MapTile.Type type) {
        int tileWidth = 16;
        int tileHeight = 16;
        int doorTileX = getPosX() / tileWidth;
        int doorTileY = getPosY() / tileHeight;

        MapTile tile1 = map.getTile(doorTileX, doorTileY);
        MapTile tile2;
        if(orientation == Orientation.VERTICAL) {
            tile2 = map.getTile(doorTileX, doorTileY + 1);
        }else {
            tile2 = map.getTile(doorTileX+1, doorTileY);
        }

        if(tile1 != null ) {
            tile1.setType(type);
        }
        if(tile2 != null) {
            tile2.setType(type);
        }
    }

    @Override
    public void useWith(Actor actor) {
        if(isOpen) {
            close();
        } else {
            open();
        }

    }

    @Override
    public Class<Actor> getUsingActorClass() {
        return Actor.class;
    }

    @Override
    public void open() {
        if(!isOpen) {
            // tiles math

            isOpen = true;
            SceneMap map = getScene().getMap();
            updateTiles(map, MapTile.Type.CLEAR);
            setAnimation(open);
            open.play();
            getScene().getGame().getOverlay().drawText("Door Opened", 50, 50).showFor(1);
            getScene().getMessageBus().publish(DOOR_OPENED, this);
        }

    }

    @Override
    public void close() {
        if(isOpen) {
            isOpen = false;
            SceneMap map = getScene().getMap();
            updateTiles(map, MapTile.Type.WALL);
            setAnimation(closed);
            closed.play();
            //updateTiles(MapTile.Type.WALL);
            getScene().getGame().getOverlay().drawText("Door Closed", 50, 50).showFor(1);
            getScene().getMessageBus().publish(DOOR_CLOSED, this);
        }

    }

    @Override
    public boolean isOpen() {
        return isOpen;
    }


}
