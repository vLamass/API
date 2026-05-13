package org.serratec.aula02.controlers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calculadora")
public class CalculadoraController {

    @GetMapping("/somar")
        public double somar(@RequestParam double a, @RequestParam double b){
            return a + b ;
        }

    @GetMapping("/subtrair")
        public double subtrair(@RequestParam double a, @RequestParam double b){
            return a - b ;
        }

    @GetMapping("/multiplicar")
        public double multiplicar(@RequestParam double a, @RequestParam double b){
            return a * b ;
        }
        
    @GetMapping("/dividir")
        public String dividir(@RequestParam double a, @RequestParam double b){
            if(b == 0){
                return "Erro divisão por zero não e permitida. ";
            }
            return "Resultado: " + a/b;
        }
}
//http://localhost:8080/calculadora/somar?a=20&b=8                         Status 200OK   Resultado = 28.0
//http://localhost:8080/calculadora/subtrair?a=20&b=8                      Status 200OK   Resultado = 12.0
//http://localhost:8080/calculadora/multiplicar?a=7&b=6                    Status 200OK   Resultado = 42.0
//http://localhost:8080/calculadora/dividir?a=15&b=3                       Status 200OK   Resultado = 5.0
//http://localhost:8080/calculadora/dividir?a=10&b=0                       Status 200OK   Resultado = Erro divisão por zero não e permitida.

// GET estou passando parametros para dentro de um metodo.
//POST estaria atribuindo valores para um metodo dentro do body.