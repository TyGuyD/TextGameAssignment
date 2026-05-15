package core;

import commands.Command;
import commands.ExamineCommand;
import commands.MoveCommand;
import commands.TakeCommand;

public final class CommandFactory {
	private CommandFactory() {
	}

	public static Command parseCommand(String input, GameEngine engine) {
		if (input == null) {
			return null;
		}

		String trimmed = input.trim();
		if (trimmed.isEmpty()) {
			return null;
		}

		String[] parts = trimmed.split("\\s+", 2);
		String verb = parts[0].toLowerCase();
		String arg = parts.length > 1 ? parts[1].trim() : "";

		return switch (verb) {
			case "look" -> new Command(engine) {
				@Override
				public void execute() {
					// No output here; GameEngine prints the room state each loop.
				}
			};
			case "inventory", "inv", "i" -> new Command(engine) {
				@Override
				public void execute() {
					System.out.println(engine.getPlayer().getInventoryDescription());
				}
			};
			case "examine", "inspect", "x" -> arg.isEmpty() ? null : new ExamineCommand(engine, arg);
			case "take", "get" -> arg.isEmpty() ? null : new TakeCommand(engine, arg);
			case "go", "move" -> arg.isEmpty() ? null : new MoveCommand(engine, arg);
			default -> null;
		};
	}
}




