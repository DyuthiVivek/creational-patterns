package com.oaes.mainapp;

import com.oaes.core.*;
import com.oaes.gate.GATEEvaluatorFactory;
import com.oaes.jee.JEEEvaluatorFactory;
import com.oaes.neet.NEETEvaluatorFactory;

public class Main {
    public static void main(String[] args) {
        String[] gateResponses = {
            "GATE MCQ Answer",
            "GATE Fill-in Answer",
            "GATE Essay Answer",
            "GATE True/False Answer",
            "GATE Numerical Answer"
        };

        String[] jeeResponses = {
            "JEE MCQ Answer",
            "JEE Fill-in Answer",
            "JEE Essay Answer",
            "JEE True/False Answer",
            "JEE Numerical Answer"
        };

        String[] neetResponses = {
            "NEET MCQ Answer",
            "NEET Fill-in Answer",
            "NEET Essay Answer",
            "NEET True/False Answer",
            "NEET Numerical Answer"
        };

        // Create GATE factory
        ExamEvaluatorFactory gateFactory = new GATEEvaluatorFactory();
        gateFactory.createMcqEvaluator().evaluate(gateResponses[0]);
        gateFactory.createFillInEvaluator().evaluate(gateResponses[1]);
        gateFactory.createEssayEvaluator().evaluate(gateResponses[2]);
        gateFactory.createTrueFalseEvaluator().evaluate(gateResponses[3]);
        gateFactory.createNumericalEvaluator().evaluate(gateResponses[4]);

        // Create JEE factory
        ExamEvaluatorFactory jeeFactory = new JEEEvaluatorFactory();
        jeeFactory.createMcqEvaluator().evaluate(jeeResponses[0]);
        jeeFactory.createFillInEvaluator().evaluate(jeeResponses[1]);
        jeeFactory.createEssayEvaluator().evaluate(jeeResponses[2]);
        jeeFactory.createTrueFalseEvaluator().evaluate(jeeResponses[3]);
        jeeFactory.createNumericalEvaluator().evaluate(jeeResponses[4]);

        // Create NEET factory
        ExamEvaluatorFactory neetFactory = new NEETEvaluatorFactory();
        neetFactory.createMcqEvaluator().evaluate(neetResponses[0]);
        neetFactory.createFillInEvaluator().evaluate(neetResponses[1]);
        neetFactory.createEssayEvaluator().evaluate(neetResponses[2]);
        neetFactory.createTrueFalseEvaluator().evaluate(neetResponses[3]);
        neetFactory.createNumericalEvaluator().evaluate(neetResponses[4]);
    }
}
