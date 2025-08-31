package com.oaes.gate.truefalse;
import com.oaes.core.truefalse.*;

public class GATETrueFalseEval implements TrueFalseEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per GATE True/False question.");
    }
}
