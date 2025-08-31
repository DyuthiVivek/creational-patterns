package com.oaes.gate;

import com.oaes.core.NumericalEvaluator;

public class GATENumericalEval implements NumericalEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated \"" + response + "\" as per GATE Numerical question.");
    }
}
