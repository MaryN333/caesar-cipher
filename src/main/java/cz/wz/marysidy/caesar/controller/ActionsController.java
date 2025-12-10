package cz.wz.marysidy.caesar.controller;

import cz.wz.marysidy.caesar.exception.CaesarException;
import cz.wz.marysidy.caesar.service.*;

public enum ActionsController {
    ENCODE(new EncoderService(), "encoded.txt"),
    DECODE(new DecoderService(),"decoded.txt"),
    BRUTEFORCE(new BruteForceService(), "bruteforce.txt"),
    ANALYZE(new AnalyzeService(), "analyzed.txt");

    private final Action action;
    private final String defaultFileName;

    ActionsController(Action action, String defaultFileName) {
        this.action = action;
        this.defaultFileName = defaultFileName;
    }

    public Action getAction() {
        return action;
    }

    public String getDefaultFileName() {
        return defaultFileName;
    }

    public static ActionsController find(String actionName){
        try {
            ActionsController actionValue = ActionsController.valueOf(actionName.toUpperCase());
            return actionValue;
        } catch(IllegalArgumentException e){
            throw new CaesarException("Unknown action: " + actionName, e);
        }
    }
}
