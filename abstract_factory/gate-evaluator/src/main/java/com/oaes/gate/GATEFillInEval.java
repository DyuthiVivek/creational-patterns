package com.oaes.gate;

import com.oaes.core.FillInEvaluator;

public class GATEFillInEval implements FillInEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated \"" + response + "\" as per GATE Fill-in-the-blank question.");
    }
}
