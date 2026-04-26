package com.tekup.soapcalculator.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    public float add(float a, float b) { return a + b; }
    public float subtract(float a, float b) { return a - b; }
    public float multiply(float a, float b) { return a * b; }

    public float divide(float a, float b) {
        if (b == 0) throw new ArithmeticException("Division par zero impossible");
        return a / b;
    }

    public float modulo(float a, float b) {
        if (b == 0) throw new ArithmeticException("Modulo par zero impossible");
        return a % b;
    }

    public float power(float a, float b) {
        return (float) Math.pow(a, b);
    }
}