package com.oaes.gate.mcq;
import com.oaes.core.mcq.*;

public class GATEMcqEvaluatorFactory extends McqEvaluatorFactory {
    public McqEvaluator createEvaluator() {
        return new GATEMcqEval();
    }
}
