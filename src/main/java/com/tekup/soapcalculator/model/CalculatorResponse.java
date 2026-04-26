package com.tekup.soapcalculator.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "CalculatorResponse", namespace = "http://tekup.com/calculator")
@XmlAccessorType(XmlAccessType.FIELD)
public class CalculatorResponse {

    @XmlElement(namespace = "http://tekup.com/calculator")
    private float result;

    public float getResult() { return result; }
    public void setResult(float result) { this.result = result; }
}