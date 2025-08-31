package com.oaes.jee.fillin;
import com.oaes.core.fillin.*;

public class JEEFillInEvaluatorFactory extends FillInEvaluatorFactory {
    public FillInEvaluator createEvaluator() {
        return new JEEFillInEval();
    }
}
