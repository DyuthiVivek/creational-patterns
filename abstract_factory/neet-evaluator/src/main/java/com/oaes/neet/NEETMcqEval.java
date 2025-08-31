package com.oaes.neet;

import com.oaes.core.*;

public class NEETMcqEval implements McqEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated \"" + response + "\" as per NEET MCQ question.");
    }
}
