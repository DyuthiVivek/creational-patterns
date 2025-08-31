package com.oaes.jee.essay;
import com.oaes.core.essay.*;

public class JEEEssayEval implements EssayEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per JEE Essay question.");
    }
}
