package cz.wz.marysidy.caesar.util;

public class Alphabet {
    private static final String rus = "ЙЦУКЕНГШЩЗХЪФЫВАПРОЛДЖЭЁЯЧСМИТЬБЮ";
    private static final String marks = ".,\"—:-!?;`|'%@#$^&*()_+=";
    private static final String numbers = "0123456789";
    public static final String FULL = rus.toLowerCase() + marks + numbers;
    public static final String PSEUDO_SPACE = "úůéíáýžřčš";

    private Alphabet() {
    }
}
