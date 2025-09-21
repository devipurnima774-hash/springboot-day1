package com.example.springboot_day1.controller;

import com.example.springboot_day1.service.CalculatorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calc")
public class CalculatorController {

    private  final  CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService){
        this.calculatorService = calculatorService;
    }

    @GetMapping("/add")
    public ResponseEntity<Double> add(@RequestParam double a, @RequestParam double b){
        return  ResponseEntity.ok(calculatorService.add(a,b));
    }

    @GetMapping("/subtract")
    public  ResponseEntity<Double> subtract(@RequestParam double a, @RequestParam double b){
        return ResponseEntity.ok(calculatorService.subtract(a,b));
    }

    @GetMapping("/multiply")
    public ResponseEntity<Double> multiply(@RequestParam double a, @RequestParam double b){
        return ResponseEntity.ok(calculatorService.multiply(a,b));
    }

    @GetMapping("/divide")
    public ResponseEntity<?> divide(@RequestParam double a, @RequestParam double b){
        try{
            double result = calculatorService.divide(a,b);
            return ResponseEntity.ok(result);
        }
        catch (IllegalArgumentException ex){
            return  ResponseEntity.badRequest().body(ex.getMessage());
        }
    }
}
