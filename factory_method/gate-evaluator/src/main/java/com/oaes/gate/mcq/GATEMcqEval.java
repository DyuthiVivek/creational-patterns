package com.oaes.gate.mcq;
import com.oaes.core.mcq.*;

public class GATEMcqEval implements McqEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per GATE MCQ question.");
    }
}
