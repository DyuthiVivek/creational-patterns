package com.oaes.core;

public interface ExamEvaluatorFactory {
    McqEvaluator createMcqEvaluator();
    FillInEvaluator createFillInEvaluator();
    EssayEvaluator createEssayEvaluator();
    TrueFalseEvaluator createTrueFalseEvaluator();
    NumericalEvaluator createNumericalEvaluator();
}
