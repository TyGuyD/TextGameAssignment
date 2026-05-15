import core.GameEngine;

public class TextGameApplication {
    public static void main(String[] args) {
        GameEngine engine = GameEngine.getInstance();
        engine.initialize();

        System.out.println("=== Welcome to the Text Adventure Game ===\n");
        System.out.println("Commands: look, examine/inspect [object], take [item], go [direction], inventory, quit\n");

        engine.run();
    }
}

