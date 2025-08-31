package com.oaes.gate.numerical;
import com.oaes.core.numerical.*;

public class GATENumericalEvaluatorFactory extends NumericalEvaluatorFactory {
    public NumericalEvaluator createEvaluator() {
        return new GATENumericalEval();
    }
}
