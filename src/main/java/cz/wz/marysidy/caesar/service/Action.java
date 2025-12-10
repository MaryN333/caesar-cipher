package cz.wz.marysidy.caesar.service;

import cz.wz.marysidy.caesar.model.Result;

public interface Action {

    Result execute(String[] parameters);
}
