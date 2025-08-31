package com.oaes.jee;

import com.oaes.core.FillInEvaluator;

public class JEEFillInEval implements FillInEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated \"" + response + "\" as per JEE Fill-in-the-blank question.");
    }
}
