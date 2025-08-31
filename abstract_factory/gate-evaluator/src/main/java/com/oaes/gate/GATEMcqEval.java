package com.oaes.gate;

import com.oaes.core.McqEvaluator;

public class GATEMcqEval implements McqEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated \"" + response + "\" as per GATE MCQ question.");
    }
}
