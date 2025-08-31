package com.oaes.neet.truefalse;
import com.oaes.core.truefalse.*;

public class NEETTrueFalseEvaluatorFactory extends TrueFalseEvaluatorFactory {
    public TrueFalseEvaluator createEvaluator() {
        return new NEETTrueFalseEval();
    }
}
