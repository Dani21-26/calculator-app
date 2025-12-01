package com.demo.calculator_app.service;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;
@Service
public class CalService {

    public BigDecimal add(BigDecimal a, BigDecimal b) {
        return a.add(b);
    }
    public BigDecimal sub(BigDecimal a, BigDecimal b) {
        return a.subtract(b);
    }
    public BigDecimal mul(BigDecimal a, BigDecimal b) {
        return a.multiply(b);
    }
    public BigDecimal div(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("No se puede dividir entre cero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);

    }
    public BigDecimal sqrt(BigDecimal a) {
        if( a.compareTo(BigDecimal.ZERO) <0 ){
            throw new ArithmeticException("No se puede dividir entre cero");
        }
        return BigDecimal.valueOf(Math.sqrt(a.doubleValue()));

    }
}
