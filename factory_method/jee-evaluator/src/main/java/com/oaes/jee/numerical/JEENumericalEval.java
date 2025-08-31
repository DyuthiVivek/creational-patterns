package com.oaes.jee.numerical;
import com.oaes.core.numerical.*;

public class JEENumericalEval implements NumericalEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per JEE Numerical question.");
    }
}
