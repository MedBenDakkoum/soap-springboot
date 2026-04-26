package com.tekup.soapcalculator.endpoint;

import com.tekup.soapcalculator.model.TemperatureRequest;
import com.tekup.soapcalculator.model.TemperatureResponse;
import com.tekup.soapcalculator.service.TemperatureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class TemperatureEndpoint {

    private static final String NAMESPACE_URI = "http://tekup.com/temperature";

    @Autowired
    private TemperatureService temperatureService;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "TemperatureRequest")
    @ResponsePayload
    public TemperatureResponse convert(@RequestPayload TemperatureRequest request) {
        TemperatureResponse response = new TemperatureResponse();
        float value = request.getValue();
        String operation = request.getOperation();

        float result = switch (operation.toLowerCase()) {
            case "celsiustofahrenheit" -> temperatureService.celsiusToFahrenheit(value);
            case "fahrenheittocelsius" -> temperatureService.fahrenheitToCelsius(value);
            case "celsiustokelvin"     -> temperatureService.celsiusToKelvin(value);
            default -> throw new IllegalArgumentException("Unknown operation: " + operation);
        };

        response.setResult(result);
        return response;
    }
}