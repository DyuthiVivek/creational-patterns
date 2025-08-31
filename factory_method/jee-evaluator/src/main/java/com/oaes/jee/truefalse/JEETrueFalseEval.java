package com.oaes.jee.truefalse;
import com.oaes.core.truefalse.*;

public class JEETrueFalseEval implements TrueFalseEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per JEE True/False question.");
    }
}
