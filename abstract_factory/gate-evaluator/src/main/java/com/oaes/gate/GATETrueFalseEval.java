package com.oaes.gate;

import com.oaes.core.TrueFalseEvaluator;

public class GATETrueFalseEval implements TrueFalseEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated \"" + response + "\" as per GATE True/False question.");
    }
}
