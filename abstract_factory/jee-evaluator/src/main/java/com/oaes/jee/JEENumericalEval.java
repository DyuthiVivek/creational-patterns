package com.oaes.jee;

import com.oaes.core.NumericalEvaluator;

public class JEENumericalEval implements NumericalEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated \"" + response + "\" as per JEE Numerical question.");
    }
}
