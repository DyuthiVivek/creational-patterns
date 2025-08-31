package com.oaes.gate.fillin;
import com.oaes.core.fillin.*;

public class GATEFillInEvaluatorFactory extends FillInEvaluatorFactory {
    public FillInEvaluator createEvaluator() {
        return new GATEFillInEval();
    }
}
