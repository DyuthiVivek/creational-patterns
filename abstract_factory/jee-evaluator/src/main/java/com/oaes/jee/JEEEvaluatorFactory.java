package com.oaes.jee;

import com.oaes.core.*;

public class JEEEvaluatorFactory implements ExamEvaluatorFactory {
    @Override
    public McqEvaluator createMcqEvaluator() {
        return new JEEMcqEval();
    }

    @Override
    public FillInEvaluator createFillInEvaluator() {
        return new JEEFillInEval();
    }

    @Override
    public EssayEvaluator createEssayEvaluator() {
        return new JEEEssayEval();
    }

    @Override
    public TrueFalseEvaluator createTrueFalseEvaluator() {
        return new JEETrueFalseEval();
    }

    @Override
    public NumericalEvaluator createNumericalEvaluator() {
        return new JEENumericalEval();
    }
}
