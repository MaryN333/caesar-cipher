package cz.wz.marysidy.caesar.app;

import cz.wz.marysidy.caesar.controller.MainController;
import cz.wz.marysidy.caesar.model.Result;
import cz.wz.marysidy.caesar.model.ResultCode;

import java.util.Arrays;

public class Application {
    private final MainController mainController;

    public Application() {
        mainController = new MainController();
    }

    public Result run(String[] args) {
        if (args == null || args.length == 0) {
            return new Result("No action specified", ResultCode.ERROR);
        }
        String action = args[0];
        String[] parameters = Arrays.copyOfRange(args, 1, args.length);
        Result result = mainController.doAction(action, parameters);
        return result;
    }
}
