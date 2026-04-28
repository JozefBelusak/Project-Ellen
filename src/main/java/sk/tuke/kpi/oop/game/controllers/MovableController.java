package sk.tuke.kpi.oop.game.controllers;

import org.jetbrains.annotations.NotNull;
//import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Input;
import sk.tuke.kpi.gamelib.KeyboardListener;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.actions.Move;

//import java.util.EnumSet;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MovableController<A extends Movable> implements KeyboardListener {
    private A movable;
    private Move<A> move;
    private Set<Direction> pressedDirections;

    private Map<Input.Key, Direction> keyDirectionMap = Map.ofEntries(
        Map.entry(Input.Key.UP, Direction.NORTH),
        Map.entry(Input.Key.DOWN, Direction.SOUTH),
        Map.entry(Input.Key.RIGHT, Direction.EAST),
        Map.entry(Input.Key.LEFT, Direction.WEST)
    );

    public MovableController(A movable) {

        this.movable = movable;
        pressedDirections = new HashSet<>();

    }

    public Move<A> getMove() {
        return move;
    }
    @Override
    public void keyPressed(@NotNull Input. Key key) {
        Direction direction = keyDirectionMap.get(key);
        if(direction != null) {
            pressedDirections.add(direction);
            updateMovement();
        }
    }

    @Override
    public void keyReleased(@NotNull Input. Key key) {
        Direction direction = keyDirectionMap.get(key);
        if(direction != null) {
            pressedDirections.remove(direction);
            updateMovement();
        }
    }

    private void updateMovement() {
        if(movable == null) {
            return;
        }
        if(move != null) {
            move.stop();
        }
        Direction combinedDirection = Direction.NONE;
        for(Direction direction : pressedDirections) {
            combinedDirection = combinedDirection.combine(direction);
        }
        move = new Move<>(combinedDirection, 300);
        move.scheduleFor(movable);
        if(combinedDirection == Direction.NONE) {
            move.stop();
        }
    }
}
