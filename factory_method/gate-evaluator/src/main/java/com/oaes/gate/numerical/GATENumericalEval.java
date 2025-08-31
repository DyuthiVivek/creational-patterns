package com.oaes.gate.numerical;
import com.oaes.core.numerical.*;

public class GATENumericalEval implements NumericalEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per GATE Numerical question.");
    }
}
