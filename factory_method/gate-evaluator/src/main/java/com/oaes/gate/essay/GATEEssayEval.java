package com.oaes.gate.essay;
import com.oaes.core.essay.*;

public class GATEEssayEval implements EssayEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per GATE Essay question.");
    }
}
