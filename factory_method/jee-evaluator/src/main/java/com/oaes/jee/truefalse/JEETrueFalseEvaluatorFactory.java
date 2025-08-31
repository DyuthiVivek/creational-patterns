package com.oaes.jee.truefalse;
import com.oaes.core.truefalse.*;

public class JEETrueFalseEvaluatorFactory extends TrueFalseEvaluatorFactory {
    public TrueFalseEvaluator createEvaluator() {
        return new JEETrueFalseEval();
    }
}
