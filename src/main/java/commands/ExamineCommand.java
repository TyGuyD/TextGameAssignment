package commands;
import core.GameEngine;
import interactions.*;

public class ExamineCommand extends Command {
    private String target;

    public ExamineCommand(GameEngine engine, String target) {
        super(engine);
        this.target = target;
    }

    @Override
    public void execute() {
        InteractionStrategy strategy = new InspectStrategy();
        String result = strategy.execute(
                engine.getCurrentRoom(),
                engine.getPlayer(),
                target
        );
        System.out.println(result);
    }
}
