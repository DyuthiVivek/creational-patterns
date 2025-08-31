package com.oaes.jee.essay;
import com.oaes.core.essay.*;

public class JEEEssayEvaluatorFactory extends EssayEvaluatorFactory {
    public EssayEvaluator createEvaluator() {
        return new JEEEssayEval();
    }
}
