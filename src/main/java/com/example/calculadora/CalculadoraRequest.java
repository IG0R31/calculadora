package com.example.calculadora;

public class CalculadoraRequest {
    private int operando1;
    private int operando2;
    private String operador;

    public CalculadoraRequest() {}

    public CalculadoraRequest(int operando1, int operando2, String operador) {
        this.operando1 = operando1;
        this.operando2 = operando2;
        this.operador = operador;
    }

    public int getOperando1() { return operando1; }
    public void setOperando1(int operando1) { this.operando1 = operando1; }
    
    public int getOperando2() { return operando2; }
    public void setOperando2(int operando2) { this.operando2 = operando2; }
    
    public String getOperador() { return operador; }
    public void setOperador(String operador) { this.operador = operador; }
}