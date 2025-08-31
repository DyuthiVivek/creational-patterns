package com.oaes.neet.essay;
import com.oaes.core.essay.*;

public class NEETEssayEval implements EssayEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per NEET Essay question.");
    }
}
