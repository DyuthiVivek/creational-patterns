package com.oaes.neet.numerical;
import com.oaes.core.numerical.*;

public class NEETNumericalEvaluatorFactory extends NumericalEvaluatorFactory {
    public NumericalEvaluator createEvaluator() {
        return new NEETNumericalEval();
    }
}
