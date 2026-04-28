package sk.tuke.kpi.oop.game.behaviours;

import sk.tuke.kpi.gamelib.Disposable;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.actions.Move;

import java.util.Random;

public class RandomlyMoving implements Behaviour<Movable> {
    private Disposable moveActor;
    @Override
    public void setUp(Movable actor) {
        if(actor == null) return;
        randomMove(actor);
    }

    private void randomMove(Movable actor) {
        if (actor == null) return;
        Random random = new Random();
        Direction[] directions = Direction.values();
        int pick = random.nextInt(directions.length);
        moveActor = new Move<>(directions[pick], 1.0F).scheduleFor(actor);
        new ActionSequence<>(
            new Wait<>(0.5F),
            new Invoke<>( () -> moveActor.dispose()),
            new Invoke<>( () -> randomMove(actor))
        ).scheduleFor(actor);

    }
}



