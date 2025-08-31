package com.oaes.jee;

import com.oaes.core.TrueFalseEvaluator;

public class JEETrueFalseEval implements TrueFalseEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated \"" + response + "\" as per JEE True/False question.");
    }
}
