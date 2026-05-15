package core;

import java.util.Scanner;

public class InputHandler {
	private static final Scanner SCANNER = new Scanner(System.in);

	private InputHandler() {
	}

	public static String getInput() {
		System.out.print("> ");
		if (!SCANNER.hasNextLine()) {
			return null;
		}
		return SCANNER.nextLine();
	}
}
