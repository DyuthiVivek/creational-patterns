package com.oaes.jee.mcq;
import com.oaes.core.mcq.*;

public class JEEMcqEval implements McqEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per JEE MCQ question.");
    }
}
