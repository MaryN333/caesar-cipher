package cz.wz.marysidy.caesar.console;

import cz.wz.marysidy.caesar.app.Application;
import cz.wz.marysidy.caesar.model.Result;

import java.util.List;
import java.util.Scanner;

public class ConsoleRunner {
    public static void main(String[] args) {
        Application application = new Application();
        args = getArgs(args);
        Result result = application.run(args);
        System.out.println(result);
    }

    public static final String MESSAGE_SELECT_MODE = """
            Please select mode:
            1. Encode
            2. Decode
            3. Brute force
            4. Analyze (under construction)
            """;

    public static final String INCORRECT_SELECTION = "Incorrect selection";

    private static String[] getArgs(String[] args) {
        if (args.length == 0) {
            Scanner scanner = new Scanner(System.in);
            Mode mode = selectMode(scanner);

            List<Question> questions = mode.questions();
            args = new String[questions.size() + 1];
            args[0] = mode.command();

            for (int i = 0; i < questions.size(); i++) {
                System.out.println(questions.get(i).prompt());
                String answer = scanner.nextLine();
                args[i + 1] = answer.isEmpty() ? questions.get(i).defaultValue() : answer;
            }
        }
        return args;
    }

    private static Mode selectMode(Scanner scanner) {
        int selection;
        do {
            System.out.println(MESSAGE_SELECT_MODE);
            String input = scanner.nextLine();
            selection = switch (input) {
                case "1" -> 0;
                case "2" -> 1;
                case "3" -> 2;
                case "4" -> 3;
                default -> {
                    System.out.println(INCORRECT_SELECTION);
                    yield -1;
                }
            };
        } while (selection < 0);
        return Mode.fromSelection(selection);
    }
}
