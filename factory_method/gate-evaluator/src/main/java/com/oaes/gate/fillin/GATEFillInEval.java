package com.oaes.gate.fillin;
import com.oaes.core.fillin.*;

public class GATEFillInEval implements FillInEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per GATE Fill-in question.");
    }
}
