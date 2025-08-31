package com.oaes.neet.fillin;
import com.oaes.core.fillin.*;

public class NEETFillInEval implements FillInEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per NEET Fill-in question.");
    }
}
