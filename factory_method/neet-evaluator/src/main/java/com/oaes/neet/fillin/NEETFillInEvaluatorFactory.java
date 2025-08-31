package com.oaes.neet.fillin;
import com.oaes.core.fillin.*;

public class NEETFillInEvaluatorFactory extends FillInEvaluatorFactory {
    public FillInEvaluator createEvaluator() {
        return new NEETFillInEval();
    }
}
