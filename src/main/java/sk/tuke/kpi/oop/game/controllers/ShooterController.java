package sk.tuke.kpi.oop.game.controllers;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Input;
import sk.tuke.kpi.gamelib.KeyboardListener;
import sk.tuke.kpi.oop.game.actions.Fire;
import sk.tuke.kpi.oop.game.characters.Armed;

public class ShooterController<A extends Armed> implements KeyboardListener {
    private A shooter;

    public ShooterController(A shootist) {
        shooter = shootist;
    }

    @Override
    public void keyPressed(@NotNull Input. Key key) {
        if(key == Input.Key.SPACE) {
            new Fire<>().scheduleFor(shooter);
        }

    }
}
