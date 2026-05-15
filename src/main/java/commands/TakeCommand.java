package commands;
import core.GameEngine;
import interactions.*;

public class TakeCommand extends Command {
    private String target;

    public TakeCommand(GameEngine engine, String target) {
        super(engine);
        this.target = target;
    }

    @Override
    public void execute() {
        InteractionStrategy strategy = new PickupStrategy();
        String result = strategy.execute(
                engine.getCurrentRoom(),
                engine.getPlayer(),
                target
        );
        System.out.println(result);
    }
}
