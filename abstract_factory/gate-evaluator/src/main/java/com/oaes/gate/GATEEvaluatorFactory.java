package com.oaes.gate;

import com.oaes.core.*;

public class GATEEvaluatorFactory implements ExamEvaluatorFactory {
    @Override
    public McqEvaluator createMcqEvaluator() {
        return new GATEMcqEval();
    }

    @Override
    public FillInEvaluator createFillInEvaluator() {
        return new GATEFillInEval();
    }

    @Override
    public EssayEvaluator createEssayEvaluator() {
        return new GATEEssayEval();
    }

    @Override
    public TrueFalseEvaluator createTrueFalseEvaluator() {
        return new GATETrueFalseEval();
    }

    @Override
    public NumericalEvaluator createNumericalEvaluator() {
        return new GATENumericalEval();
    }
}
