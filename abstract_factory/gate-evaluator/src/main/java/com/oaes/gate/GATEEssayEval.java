package com.oaes.gate;

import com.oaes.core.EssayEvaluator;

public class GATEEssayEval implements EssayEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated \"" + response + "\" as per GATE Essay question.");
    }
}
