package com.oaes.mainapp;

import com.oaes.core.mcq.*;
import com.oaes.core.fillin.*;
import com.oaes.core.essay.*;
import com.oaes.core.truefalse.*;
import com.oaes.core.numerical.*;

import com.oaes.gate.mcq.*;
import com.oaes.gate.fillin.*;
import com.oaes.gate.essay.*;
import com.oaes.gate.truefalse.*;
import com.oaes.gate.numerical.*;

import com.oaes.jee.mcq.*;
import com.oaes.jee.fillin.*;
import com.oaes.jee.essay.*;
import com.oaes.jee.truefalse.*;
import com.oaes.jee.numerical.*;

import com.oaes.neet.mcq.*;
import com.oaes.neet.fillin.*;
import com.oaes.neet.essay.*;
import com.oaes.neet.truefalse.*;
import com.oaes.neet.numerical.*;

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

        // GATE
        McqEvaluator gateMcq = new GATEMcqEvaluatorFactory().createEvaluator();
        FillInEvaluator gateFillIn = new GATEFillInEvaluatorFactory().createEvaluator();
        EssayEvaluator gateEssay = new GATEEssayEvaluatorFactory().createEvaluator();
        TrueFalseEvaluator gateTF = new GATETrueFalseEvaluatorFactory().createEvaluator();
        NumericalEvaluator gateNumerical = new GATENumericalEvaluatorFactory().createEvaluator();

        gateMcq.evaluate(gateResponses[0]);
        gateFillIn.evaluate(gateResponses[1]);
        gateEssay.evaluate(gateResponses[2]);
        gateTF.evaluate(gateResponses[3]);
        gateNumerical.evaluate(gateResponses[4]);

        // JEE
        McqEvaluator jeeMcq = new JEEMcqEvaluatorFactory().createEvaluator();
        FillInEvaluator jeeFillIn = new JEEFillInEvaluatorFactory().createEvaluator();
        EssayEvaluator jeeEssay = new JEEEssayEvaluatorFactory().createEvaluator();
        TrueFalseEvaluator jeeTF = new JEETrueFalseEvaluatorFactory().createEvaluator();
        NumericalEvaluator jeeNumerical = new JEENumericalEvaluatorFactory().createEvaluator();

        jeeMcq.evaluate(jeeResponses[0]);
        jeeFillIn.evaluate(jeeResponses[1]);
        jeeEssay.evaluate(jeeResponses[2]);
        jeeTF.evaluate(jeeResponses[3]);
        jeeNumerical.evaluate(jeeResponses[4]);

        // NEET
        McqEvaluator neetMcq = new NEETMcqEvaluatorFactory().createEvaluator();
        FillInEvaluator neetFillIn = new NEETFillInEvaluatorFactory().createEvaluator();
        EssayEvaluator neetEssay = new NEETEssayEvaluatorFactory().createEvaluator();
        TrueFalseEvaluator neetTF = new NEETTrueFalseEvaluatorFactory().createEvaluator();
        NumericalEvaluator neetNumerical = new NEETNumericalEvaluatorFactory().createEvaluator();

        neetMcq.evaluate(neetResponses[0]);
        neetFillIn.evaluate(neetResponses[1]);
        neetEssay.evaluate(neetResponses[2]);
        neetTF.evaluate(neetResponses[3]);
        neetNumerical.evaluate(neetResponses[4]);
    }
}
