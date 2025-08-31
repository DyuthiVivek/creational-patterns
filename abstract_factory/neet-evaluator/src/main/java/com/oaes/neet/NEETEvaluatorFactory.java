package com.oaes.neet;

import com.oaes.core.*;

public class NEETEvaluatorFactory implements ExamEvaluatorFactory {
    @Override
    public McqEvaluator createMcqEvaluator() {
        return new NEETMcqEval();
    }

    @Override
    public FillInEvaluator createFillInEvaluator() {
        return new NEETFillInEval();
    }

    @Override
    public EssayEvaluator createEssayEvaluator() {
        return new NEETEssayEval();
    }

    @Override
    public TrueFalseEvaluator createTrueFalseEvaluator() {
        return new NEETTrueFalseEval();
    }

    @Override
    public NumericalEvaluator createNumericalEvaluator() {
        return new NEETNumericalEval();
    }
}
