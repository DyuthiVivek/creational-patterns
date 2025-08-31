package com.oaes.gate.truefalse;
import com.oaes.core.truefalse.*;

public class GATETrueFalseEvaluatorFactory extends TrueFalseEvaluatorFactory {
    public TrueFalseEvaluator createEvaluator() {
        return new GATETrueFalseEval();
    }
}
