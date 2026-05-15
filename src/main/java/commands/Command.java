package commands;
import core.GameEngine;

public abstract class Command {
    protected GameEngine engine;

    public Command(GameEngine engine) {
        this.engine = engine;
    }

    public abstract void execute();
}
