package com.its.esercizi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/esercizi")

public class EsUno1 {

    @GetMapping("/addizione")

    public int somma(@RequestParam int num1, @RequestParam int num2) {
        return num1 + num2;
    }

    @GetMapping("/sottrazione")
    public String sottrazione(@RequestParam int num1, @RequestParam int num2) {
        if(num1 < num2){
            return "il primo numero deve essere maggiore del secondo";
        }else
        return "" + (num1 - num2);
    }

    @GetMapping("/moltiplicazione")
    public int moltiplicazione(@RequestParam int num1, @RequestParam int num2) {
        return num1 * num2;
    }

    @GetMapping("/divisione")
    public String divisione(@RequestParam double num1, @RequestParam double num2) {
        if(num2 == 0){
            return "un numero non è divisibile per 0";
        }
        return "" + (num1 / num2);
    }

}
