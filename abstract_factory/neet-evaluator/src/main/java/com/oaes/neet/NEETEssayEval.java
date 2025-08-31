package com.oaes.neet;

import com.oaes.core.*;

public class NEETEssayEval implements EssayEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated \"" + response + "\" as per NEET Essay question.");
    }
}
