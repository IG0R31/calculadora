package com.example.calculadora;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/calculadora")
public class CalculadoraController {

    @Autowired
    private CalculadoraService calculadoraService;

    @GetMapping
    public String mostrarCalculadora(Model model) {
        model.addAttribute("resultado", "");
        model.addAttribute("operando1", "");
        model.addAttribute("operando2", "");
        model.addAttribute("operador", "+");
        return "calculadora";
    }

    @PostMapping("/calcular")
    public String calcular(@RequestParam int operando1,
                          @RequestParam int operando2,
                          @RequestParam String operador,
                          Model model) {
        try {
            int resultado = calculadoraService.calcular(operando1, operando2, operador);
            model.addAttribute("resultado", "Resultado: " + resultado);
        } catch (Exception e) {
            model.addAttribute("resultado", "Erro: " + e.getMessage());
        }
        
        model.addAttribute("operando1", operando1);
        model.addAttribute("operando2", operando2);
        model.addAttribute("operador", operador);
        
        return "calculadora";
    }

    @PostMapping("/api/calcular")
    @ResponseBody
    public String calcularApi(@RequestParam int operando1,
                             @RequestParam int operando2,
                             @RequestParam String operador) {
        try {
            int resultado = calculadoraService.calcular(operando1, operando2, operador);
            return String.valueOf(resultado);
        } catch (Exception e) {
            return "Erro: " + e.getMessage();
        }
    }
}