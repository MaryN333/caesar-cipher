package cz.wz.marysidy.caesar.console;

import java.util.List;

public enum Mode {

    ENCODE(
            "encode",
            List.of(
                    new Question("Enter source (Enter = text.txt)", "text.txt"),
                    new Question("Enter destination (Enter = encoded.txt)", "encoded.txt"),
                    new Question("Enter key (int number OR Enter = 1)", "1")
            )
    ),

    DECODE(
            "decode",
            List.of(
                    new Question("Enter source (Enter = encoded.txt)", "encoded.txt"),
                    new Question("Enter destination (Enter = decoded.txt)", "decoded.txt"),
                    new Question("Enter key (int number OR Enter = 1)", "1")
            )
    ),

    BRUTEFORCE(
            "bruteforce",
            List.of(
                    new Question("Enter source (Enter = encoded.txt)", "encoded.txt"),
                    new Question("Enter destination (Enter = bruteforce.txt)", "bruteforce.txt")
            )
    ),

    ANALYZE(
            "analyze",
            List.of(
                    new Question("Enter source (Enter = encoded.txt)", "encoded.txt"),
                    new Question("Enter dictionary (Enter = dict.txt)", "dict.txt"),
                    new Question("Enter destination (Enter = analyzed.txt)", "analyzed.txt")
            )
    );

    private final String command;
    private final List<Question> questions;

    Mode(String command, List<Question> questions) {
        this.command = command;
        this.questions = questions;
    }

    public String command() {
        return command;
    }

    public List<Question> questions() {
        return questions;
    }

    public static Mode fromSelection(int choice) {
        return values()[choice];
    }
}
