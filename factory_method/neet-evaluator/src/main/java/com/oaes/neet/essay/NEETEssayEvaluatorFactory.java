package com.oaes.neet.essay;
import com.oaes.core.essay.*;

public class NEETEssayEvaluatorFactory extends EssayEvaluatorFactory {
    public EssayEvaluator createEvaluator() {
        return new NEETEssayEval();
    }
}
