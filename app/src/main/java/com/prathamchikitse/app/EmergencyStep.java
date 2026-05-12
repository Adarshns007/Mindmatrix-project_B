package com.prathamchikitse.app;

public class EmergencyStep {
    private int stepNumber;
    private String instruction;
    private String instructionKannada;

    public EmergencyStep(int stepNumber, String instruction, String instructionKannada) {
        this.stepNumber = stepNumber;
        this.instruction = instruction;
        this.instructionKannada = instructionKannada;
    }

    public int getStepNumber() { return stepNumber; }
    public String getInstruction() { return instruction; }
    public String getInstructionKannada() { return instructionKannada; }
}
