package com.oaes.jee.fillin;
import com.oaes.core.fillin.*;

public class JEEFillInEval implements FillInEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per JEE Fill-in question.");
    }
}
