package com.tekup.soapcalculator.service;

import org.springframework.stereotype.Service;

@Service
public class TemperatureService {

    public float celsiusToFahrenheit(float c) {
        return c * 9f / 5f + 32;
    }

    public float fahrenheitToCelsius(float f) {
        return (f - 32) * 5f / 9f;
    }

    public float celsiusToKelvin(float c) {
        return c + 273.15f;
    }
}