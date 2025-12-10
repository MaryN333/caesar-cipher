package cz.wz.marysidy.caesar.service;

import cz.wz.marysidy.caesar.model.Result;
import cz.wz.marysidy.caesar.model.ResultCode;
import cz.wz.marysidy.caesar.util.Alphabet;

import java.util.List;

public class BruteForceService implements Action {
    private static final List<String> COMMON_WORDS = List.of(
            " и ", " в ", " не ", " на ", " что ", " с ", " я ", " он ", " она ", " это "
    );

    @Override
    public Result execute(String[] parameters) {
        if (parameters.length < 1) {
            return new Result("Missing text for bruteforce", ResultCode.ERROR);
        }

        String encryptedText = parameters[0];
        if (encryptedText.isBlank()) {
            return new Result("", ResultCode.OK);
        }

        String bestText = "";
        int bestScore = -1;
        int bestKey = -1;
        int attempts = 0;

        for (int key = 1; key < Alphabet.FULL.length(); key++) {
            attempts++;

            String decoded = decode(encryptedText, key);
            int score = score(decoded);

            if (score > bestScore) {
                bestScore = score;
                bestText = decoded;
                bestKey = key;
            }
        }

        String resultText = """
                ===== BRUTEFORCE RESULT =====
                Attempts: %d
                Best key: %d

                %s
                =============================
                """.formatted(attempts, bestKey, bestText);

        return new Result(resultText, ResultCode.OK);
    }


    private String decode(String text, int key) {
        StringBuilder sb = new StringBuilder();

        for (char c : text.toCharArray()) {
            // восстановление пробела
            if (Alphabet.PSEUDO_SPACE.indexOf(c) >= 0) {
                sb.append(' ');
                continue;
            }

            int index = Alphabet.FULL.indexOf(c);
            if (index == -1) {
                sb.append(c);
            } else {
                int newIndex =
                        (index - key + Alphabet.FULL.length())
                                % Alphabet.FULL.length();
                sb.append(Alphabet.FULL.charAt(newIndex));
            }
        }
        return sb.toString();
    }

    private int score(String text) {
        int score = 0;
        score += count(text, ' ') * 2;

        for (String word : COMMON_WORDS) {
            if (text.contains(word)) {
                score += 20;
            }
        }
        return score;
    }

    private int count(String text, char c) {
        int cnt = 0;
        for (char ch : text.toCharArray()) {
            if (ch == c) cnt++;
        }
        return cnt;
    }
}
