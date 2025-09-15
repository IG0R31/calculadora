package com.example.calculadora;

import org.springframework.stereotype.Service;

@Service
public class CalculadoraService {
    
    public int calcular(int a, int b, String operacao) {
        switch (operacao) {
            case "somar":
                return a + b;
            case "subtrair":
                return a - b;
            case "multiplicar":
                return a * b;
            case "dividir":
                if (b == 0) throw new ArithmeticException("Divisão por zero");
                return a / b;
            default:
                throw new IllegalArgumentException("Operação inválida: " + operacao);
        }
    }
}
