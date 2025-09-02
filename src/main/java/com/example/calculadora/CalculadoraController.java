package com.example.calculadora;

import uel.br.calculadora.model.CalculadoraRequest;
import uel.br.calculadora.model.CalculadoraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/calculadora")
public class CalculadoraController {

    @Autowired
    private CalculadoraService calculadoraService;a

    @GetMapping
    public String calcularGet(@RequestParam int operando1, @RequestParam int operando2, @RequestParam String operador) {
    try {
            int resultado = calculadoraService.calcular(operando1, operando2, operador);
            return "<html><body><h1>O resultado é igual a: " + resultado + "</h1></body></html>";
        } catch (Exception e) {
            return "<html><body><h1>Erro: " + e.getMessage() + "</h1></body></html>";
        }
    }

    @PostMapping
    public String calcularPost(@RequestBody CalculadoraRequest request){
        try{
            int resultado = calculadoraService.calcular(request.getOperando1(), request.getOperacao2, request.getOperador());
            return "<html><body><h1>O resultado é igual a: " + e.getMessage() + "</h1></body></html>";
        } catch (Exception e) {
            return "<html><body><h1>Erro: " + e.getMessage() + "</h1><body</html>"
        }
    }   
}
