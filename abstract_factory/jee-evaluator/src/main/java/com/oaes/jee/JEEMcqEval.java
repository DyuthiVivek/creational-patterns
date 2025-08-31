package com.oaes.jee;

import com.oaes.core.McqEvaluator;

public class JEEMcqEval implements McqEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated \"" + response + "\" as per JEE MCQ question.");
    }
}
