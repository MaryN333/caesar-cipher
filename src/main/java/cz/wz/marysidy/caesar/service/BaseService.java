package cz.wz.marysidy.caesar.service;

import cz.wz.marysidy.caesar.exception.CaesarException;

public abstract class BaseService implements Action {

    protected ParsedParams parseParams(String[] parameters) {
        if (parameters.length < 2) {
            throw new CaesarException("Missing parameters");
        }

        String text = parameters[0];
        if (text == null) {
            throw new CaesarException("Text cannot be null");
        }
        int key;

        try {
            key = Integer.parseInt(parameters[1]);
        } catch (NumberFormatException e) {
            throw new CaesarException("Invalid key: " + parameters[1]);
        }

        return new ParsedParams(text, key);
    }

    protected record ParsedParams(String text, int key) {}
}
