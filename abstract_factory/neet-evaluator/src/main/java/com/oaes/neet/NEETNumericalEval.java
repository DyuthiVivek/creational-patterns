package com.oaes.neet;

import com.oaes.core.NumericalEvaluator;

public class NEETNumericalEval implements NumericalEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated \"" + response + "\" as per NEET Numerical question.");
    }
}
