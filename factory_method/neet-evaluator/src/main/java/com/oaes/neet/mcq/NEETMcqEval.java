package com.oaes.neet.mcq;
import com.oaes.core.mcq.*;

public class NEETMcqEval implements McqEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per NEET MCQ question.");
    }
}
