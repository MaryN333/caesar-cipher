package cz.wz.marysidy.caesar.repository;

import cz.wz.marysidy.caesar.model.Result;
import cz.wz.marysidy.caesar.model.ResultCode;
import cz.wz.marysidy.caesar.service.Action;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class FileRepository {

    public Result processByLine(String inputPath, String outputPath, int key, Action action){
        Path outPath = Path.of(outputPath);
        Path tmpPath = outPath.resolveSibling(outPath.getFileName() + ".tmp");

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(inputPath), StandardCharsets.UTF_8));
             BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(tmpPath.toFile()), StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                Result result = action.execute(new String[]{line.toLowerCase(), String.valueOf(key)});

                if (result.getResultCode() != ResultCode.OK) {
                    try {
                        Files.deleteIfExists(tmpPath);
                    } catch (IOException ignored) {}
                    return result;
                }
                writer.write(result.getMessage());
                writer.newLine();
            }
        } catch (IOException e) {
            try {
                Files.deleteIfExists(tmpPath);
            } catch (IOException ignored) {}

            return new Result("File error: " + e.getMessage(), ResultCode.ERROR);
        }

        try {
            Files.move(tmpPath, outPath, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (IOException e) {
            return new Result("Unable to move temp file: " + e.getMessage(), ResultCode.ERROR);
        }

        return new Result("File processed successfully", ResultCode.OK);
    }

    public Result readWholeFile(String inputPath) {
        try {
            Path path = Path.of(inputPath);

            if (!Files.exists(path)) {
                return new Result("File not found: " + inputPath, ResultCode.ERROR);
            }
            String text = Files.readString(path, StandardCharsets.UTF_8);
            return new Result(text, ResultCode.OK);
        } catch (IOException e) {
            return new Result("File read error: " + e.getMessage(), ResultCode.ERROR);
        }
    }

    public Result writeWholeFile(String outputPath, String content) {
        try {
            Path path = Path.of(outputPath);

            Files.writeString(path, content, StandardCharsets.UTF_8);
            return new Result("File written successfully", ResultCode.OK);
        } catch (IOException e) {
            return new Result("Write error: " + e.getMessage(), ResultCode.ERROR);
        }
    }
}



//public class FileRepository {
//
//    public Result processByLine(String inputPath, String outputPath, int key, Action action){
//
//        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(inputPath), StandardCharsets.UTF_8));
//             BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(outputPath), StandardCharsets.UTF_8))) {
//
//            String line;
//            while ((line = reader.readLine()) != null) {
//                Result result = action.execute(new String[]{line.toLowerCase(), String.valueOf(key)});
//
//                //может выкинуть лучше исключение???
//                if (result.getResultCode() != ResultCode.OK) return result;
//
//                writer.write(result.getMessage());
//                writer.newLine();
//            }
//            return new Result("File processed successfully", ResultCode.OK);
//        } catch (IOException e) {
//            return new Result("File error: " + e.getMessage(), ResultCode.ERROR);
//        }
//    }
//
//    public Result readWholeFile(String inputPath) {
//        try {
//            Path path = Path.of(inputPath);
//
//            if (!Files.exists(path)) {
//                return new Result("File not found: " + inputPath, ResultCode.ERROR);
//            }
//            String text = Files.readString(path, StandardCharsets.UTF_8);
//            return new Result(text, ResultCode.OK);
//        } catch (IOException e) {
//            return new Result("File read error: " + e.getMessage(), ResultCode.ERROR);
//        }
//    }
//
//    public Result writeWholeFile(String outputPath, String content) {
//        try {
//            Path path = Path.of(outputPath);
//
//            Files.writeString(path, content, StandardCharsets.UTF_8);
//            return new Result("File written successfully", ResultCode.OK);
//        } catch (IOException e) {
//            return new Result("Write error: " + e.getMessage(), ResultCode.ERROR);
//        }
//    }
//}
