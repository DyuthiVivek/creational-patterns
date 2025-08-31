package com.oaes.neet.mcq;
import com.oaes.core.mcq.*;

public class NEETMcqEvaluatorFactory extends McqEvaluatorFactory {
    public McqEvaluator createEvaluator() {
        return new NEETMcqEval();
    }
}
