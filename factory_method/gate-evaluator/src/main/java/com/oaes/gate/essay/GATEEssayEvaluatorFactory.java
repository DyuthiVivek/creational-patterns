package com.oaes.gate.essay;
import com.oaes.core.essay.*;

public class GATEEssayEvaluatorFactory extends EssayEvaluatorFactory {
    public EssayEvaluator createEvaluator() {
        return new GATEEssayEval();
    }
}
