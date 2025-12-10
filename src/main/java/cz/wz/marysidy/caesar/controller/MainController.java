package cz.wz.marysidy.caesar.controller;

import cz.wz.marysidy.caesar.model.Result;
import cz.wz.marysidy.caesar.model.ResultCode;
import cz.wz.marysidy.caesar.repository.FileRepository;
import cz.wz.marysidy.caesar.service.Action;
import cz.wz.marysidy.caesar.service.AnalyzeService;
import cz.wz.marysidy.caesar.service.BruteForceService;

import java.nio.file.Path;

public class MainController {
    public Result doAction(String actionName, String[] parameters) {
        ActionsController actionController = ActionsController.find(actionName);
        Action action = actionController.getAction();
        FileRepository fileRepository = new FileRepository();

        String inputPath = resolvePath(parameters.length > 0 ? parameters[0] : null, "text.txt");
        String outputPath = resolvePath(parameters.length > 1 ? parameters[1] : null, actionController.getDefaultFileName());

        if (action instanceof BruteForceService || action instanceof AnalyzeService) {
            Result readResult = fileRepository.readWholeFile(inputPath);
            if (readResult.getResultCode() != ResultCode.OK) {
                return readResult;
            }

            Result processed = action.execute(new String[]{readResult.getMessage()});
            if (processed.getResultCode() != ResultCode.OK) {
                return processed;
            }
            return fileRepository.writeWholeFile(outputPath, processed.getMessage());
        }

        int key = 1;
        if (parameters.length > 2 && !parameters[2].isBlank()) {
            try {
                key = Integer.parseInt(parameters[2]);
            } catch (NumberFormatException e) {
                return new Result("Invalid key: " + parameters[2], ResultCode.ERROR);
            }
        }
        return fileRepository.processByLine(inputPath, outputPath, key, action);
    }

    private String resolvePath(String input, String defaultFileName) {
        // the folder text в корне проекта
        Path baseDir = Path.of(System.getProperty("user.dir"), "text");

        if (input == null || input.isBlank()) {
            return baseDir.resolve(defaultFileName).toString();
        }
        Path path = Path.of(input);

        // if just a file name
        if (!path.isAbsolute()) {
            return baseDir.resolve(input).toString();
        }

        // full path
        return input;
    }
}
