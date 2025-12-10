package cz.wz.marysidy.caesar.service;

import cz.wz.marysidy.caesar.model.Result;
import cz.wz.marysidy.caesar.model.ResultCode;

public class AnalyzeService  implements Action{
    @Override
    public Result execute(String[] parameters) {
        return new Result("Analyze mode is under construction", ResultCode.ERROR);
    }
}
