package com.oaes.jee;

import com.oaes.core.EssayEvaluator;

public class JEEEssayEval implements EssayEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated \"" + response + "\" as per JEE Essay question.");
    }
}
