package com.demo.calculator_app.validator;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class CalValidate {

    public BigDecimal parseNumber(String input) {
        try {
            return new BigDecimal(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Entrada inválida: " + input);
        }
    }
    public void validateOperation(String op) {
        if (!op.equals("+") && !op.equals("-") && !op.equals("*") && !op.equals("/") && !op.equals("raiz")) {
            throw new IllegalArgumentException("Operación inválida: " + op);
        }
    }
}
