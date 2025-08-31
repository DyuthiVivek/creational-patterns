package com.oaes.neet;

import com.oaes.core.*;

public class NEETFillInEval implements FillInEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated \"" + response + "\" as per NEET Fill-in-the-blank question.");
    }
}
