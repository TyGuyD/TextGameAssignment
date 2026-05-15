package core;
import player.Player;
import rooms.Room;
import rooms.RoomFactory;
import commands.Command;

public class GameEngine {
    private static GameEngine instance;
    private Player player;
    private Room currentRoom;
    private boolean isRunning;

    private GameEngine() {
        // Private constructor - prevents instantiation
    }

    public static synchronized GameEngine getInstance() {
        if (instance == null) {
            instance = new GameEngine();
        }
        return instance;
    }

    public void initialize() {
        this.player = new Player("Hero");
        this.currentRoom = RoomFactory.createRoom("entrance");
        this.isRunning = true;
    }

    public void run() {
        while (isRunning) {
            displayCurrentRoom();
            processCommand(InputHandler.getInput());
        }
    }

    private void displayCurrentRoom() {
        if (currentRoom == null) {
            System.out.println("You are nowhere.");
            return;
        }

        // Keep it simple: description + items.
        System.out.println();
        System.out.println(currentRoom.getName());
        System.out.println(currentRoom.getDescription());
        System.out.println(currentRoom.getItemsDescription());
        System.out.println(currentRoom.getExitsDescription());
        System.out.println();
    }

    private void processCommand(String input) {
        if (input == null) {
            isRunning = false;
            return;
        }

        String trimmed = input.trim();
        if (trimmed.equalsIgnoreCase("quit") || trimmed.equalsIgnoreCase("exit")) {
            isRunning = false;
            System.out.println("Goodbye!");
            return;
        }

        Command command = CommandFactory.parseCommand(trimmed, this);
        if (command == null) {
            System.out.println("I don't understand. Try: look, examine <thing>, take <item>, go <direction>, inventory, quit");
            return;
        }
        command.execute();
    }

    public void moveToRoom(Room room) {
        this.currentRoom = room;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    public Player getPlayer() {
        return player;
    }
}

