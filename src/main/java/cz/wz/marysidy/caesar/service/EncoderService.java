package cz.wz.marysidy.caesar.service;

import cz.wz.marysidy.caesar.exception.CaesarException;
import cz.wz.marysidy.caesar.model.Result;
import cz.wz.marysidy.caesar.model.ResultCode;
import cz.wz.marysidy.caesar.util.Alphabet;
import java.util.Random;

public class EncoderService extends BaseService {
    private final Random random = new Random();

    @Override
    public Result execute(String[] parameters) {
        try {
            BaseService.ParsedParams p = parseParams(parameters);
            String encoded = encode(p.text(), p.key());
            return new Result(encoded, ResultCode.OK);
        } catch (CaesarException e) {
            return new Result(e.getMessage(), ResultCode.ERROR);
        }
    }

    private String encode(String text, int key) {
        StringBuilder encrypted = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (c == ' ') {
                char pseudo = Alphabet.PSEUDO_SPACE.charAt(random.nextInt(Alphabet.PSEUDO_SPACE.length()));
                encrypted.append(pseudo);
                continue;
            }

            int index = Alphabet.FULL.indexOf(c);
            if (index == -1) {
                encrypted.append(c);
            } else {
                int newIndex = (index + key + Alphabet.FULL.length()) % Alphabet.FULL.length();
                encrypted.append(Alphabet.FULL.charAt(newIndex));
            }
        }
        return encrypted.toString();
    }
}
