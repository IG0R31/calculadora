package com.example.calculadora;

public class CalculadoraRequest {
    private double operacao1;
    private double operacao2;
    private String operador;

    public CalculadoraRequest(){}

    public CalculadoraRequest(double operacao1, double operacao2, String operador) {
        this.operacao1 = operacao1;
        this.operacao2 = operacao2;
        this.operador = operador;
    }

    //aplicando getters e setters
    public double getOperacao1() {
        return operacao1;
    }
    public void setOperacao1(double operacao1) {
        this.operacao1 = operacao1;
    }
    public double getOperacao2() {
        return operacao2;
    }
    public void setOperacao2(double operacao2) {
        this.operacao2 = operacao2;
    }
    public String getOperador() {
        return operador;
    }
    public void setOperador(String operador) {
        this.operador = operador;
    }
  
}
