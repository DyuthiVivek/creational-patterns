package com.oaes.jee.mcq;
import com.oaes.core.mcq.*;

public class JEEMcqEvaluatorFactory extends McqEvaluatorFactory {
    public McqEvaluator createEvaluator() {
        return new JEEMcqEval();
    }
}
