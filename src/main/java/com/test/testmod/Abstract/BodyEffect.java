package com.test.testmod.Abstract;

// A class that defines things like bleeding, lowered consciousness, impaired heart function, etc.
// It represents a deviation from normal function
public class BodyEffect {
    public static enum Operation {
        ADDITION,
        MULTIPLICATION
    }
    
    public final String bodyField;
    public final Operation operation;
    public float operand;

    public BodyEffect(String bodyField, Operation operation, float operand) {
        this.bodyField = bodyField;
        this.operation = operation;
        this.operand = operand;
    }

    public String getBodyField() {
        return bodyField;
    }

    public Operation getOperation() {
        return operation;
    }

    public float getOperand() {
        return operand;
    }

    public void setOperand(float newOperand) {
        operand = newOperand;
    }
}
