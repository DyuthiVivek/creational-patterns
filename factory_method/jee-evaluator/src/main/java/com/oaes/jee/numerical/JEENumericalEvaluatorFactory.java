package com.oaes.jee.numerical;
import com.oaes.core.numerical.*;

public class JEENumericalEvaluatorFactory extends NumericalEvaluatorFactory {
    public NumericalEvaluator createEvaluator() {
        return new JEENumericalEval();
    }
}
