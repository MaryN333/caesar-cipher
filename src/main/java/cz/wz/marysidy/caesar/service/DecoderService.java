package cz.wz.marysidy.caesar.service;

import cz.wz.marysidy.caesar.exception.CaesarException;
import cz.wz.marysidy.caesar.model.Result;
import cz.wz.marysidy.caesar.model.ResultCode;
import cz.wz.marysidy.caesar.util.Alphabet;

public class DecoderService extends BaseService {

    @Override
    public Result execute(String[] parameters) {
        try {
            ParsedParams p = parseParams(parameters);
            String decoded = decode(p.text(), p.key());
            return new Result(decoded, ResultCode.OK);
        } catch (CaesarException e) {
            return new Result(e.getMessage(), ResultCode.ERROR);
        }
    }

    private String decode(String text, int key) {
        StringBuilder decrypted = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (Alphabet.PSEUDO_SPACE.indexOf(c) != -1) {
                decrypted.append(' ');
                continue;
            }

            int index = Alphabet.FULL.indexOf(c);
            if (index == -1) {
                // Символ не в алфавите, оставляем как есть
                decrypted.append(c);
            } else {
                // Расшифровка
                int newIndex = (index - key + Alphabet.FULL.length()) % Alphabet.FULL.length();
                decrypted.append(Alphabet.FULL.charAt(newIndex));
            }
        }
        return decrypted.toString();
    }
}
