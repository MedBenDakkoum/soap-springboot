package com.tekup.soapcalculator.endpoint;

import com.tekup.soapcalculator.model.CalculatorRequest;
import com.tekup.soapcalculator.model.CalculatorResponse;
import com.tekup.soapcalculator.service.CalculatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class CalculatorEndpoint {

    private static final String NAMESPACE_URI = "http://tekup.com/calculator";

    @Autowired
    private CalculatorService calculatorService;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CalculatorRequest")
    @ResponsePayload
    public CalculatorResponse calculate(@RequestPayload CalculatorRequest request) {
        CalculatorResponse response = new CalculatorResponse();
        float a = request.getA();
        float b = request.getB();
        String operation = request.getOperation();

        float result = switch (operation.toLowerCase()) {
            case "add"      -> calculatorService.add(a, b);
            case "subtract" -> calculatorService.subtract(a, b);
            case "multiply" -> calculatorService.multiply(a, b);
            case "divide"   -> calculatorService.divide(a, b);
            case "modulo"   -> calculatorService.modulo(a, b);
            case "power"    -> calculatorService.power(a, b);
            default -> throw new IllegalArgumentException("Unknown operation: " + operation);
        };

        response.setResult(result);
        return response;
    }
}