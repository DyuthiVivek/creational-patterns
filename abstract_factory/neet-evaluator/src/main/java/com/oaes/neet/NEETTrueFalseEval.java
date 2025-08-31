package com.oaes.neet;

import com.oaes.core.*;

public class NEETTrueFalseEval implements TrueFalseEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated \"" + response + "\" as per NEET True/False question.");
    }
}
