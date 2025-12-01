package com.demo.calculator_app.runner;

import com.demo.calculator_app.service.CalService;
import com.demo.calculator_app.validator.CalValidate;
import org.springframework.stereotype.Component;
import org.springframework.boot.CommandLineRunner;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Component
public class CalRunner implements CommandLineRunner {

    private final CalService calService;
    private final CalValidate validate;

    public CalRunner(CalService calService, CalValidate validate) {
        this.calService = calService;
        this.validate = validate;
    }

    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        List<String> history = new ArrayList<>();
        System.out.println("== Calculadora Profesional ==");

        while (true) {
            try {
                System.out.print("\nIngrese el primer número o 's' Para salir: ");
                String input = scanner.nextLine();
                if (input.equalsIgnoreCase("s")) break;

                BigDecimal num1 = validate.parseNumber(input);

                System.out.print("Ingrese la operación (+, -, *, /, raiz): ");
                String operation = scanner.nextLine();
                validate.validateOperation(operation);

                BigDecimal result;
                String operationRecord;

                if (operation.equals("raiz")) {
                    result = calService.sqrt(num1);
                    operationRecord = operation + "(" + num1 + ") = " + result;
                } else {
                    System.out.print("Ingrese el segundo número: ");
                    BigDecimal num2 = validate.parseNumber(scanner.nextLine());

                    switch (operation) {
                        case "+" -> result = calService.add(num1, num2);
                        case "-" -> result = calService.sub(num1, num2);
                        case "*" -> result = calService.mul(num1, num2);
                        case "/" -> result = calService.div(num1, num2);
                        default -> throw new IllegalArgumentException("Operación desconocida");
                    }

                    operationRecord = num1 + " " + operation + " " + num2 + " = " + result;
                }

                history.add(operationRecord);
                System.out.println("Resultado: " + result);
                System.out.println("Historial de operaciones:");
                history.forEach(System.out::println);

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("Gracias por usar la calculadora.");
        scanner.close();
    }
}
