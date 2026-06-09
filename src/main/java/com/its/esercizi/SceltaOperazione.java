package com.its.esercizi;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/scelta")
public class SceltaOperazione {

    @GetMapping("/menu/{operazione}")
    public String scegli(
            @RequestParam double num1,
            @RequestParam double num2,
            @PathVariable String operazione) {

        switch (operazione) {
            case "addizione":
                return "" + (num1 + num2);
            case "sottrazione":
                if (num1 < num2) {
                    return "il primo numero deve essere maggiore del secondo";
                } else {
                    return "" + (num1 - num2);
                }
            case "moltiplicazione":
                return "" + (num1 * num2);

            case "divisione":
                if (num2 == 0) {
                    return "un numero non è divisibile per 0";
                } else {
                    return "" + (num1 / num2);
                }
            default:
                return "Operazione non riconosciuta";
        }
    }
}

