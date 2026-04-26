package com.tekup.soapcalculator.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "CalculatorRequest", namespace = "http://tekup.com/calculator")
@XmlAccessorType(XmlAccessType.FIELD)
public class CalculatorRequest {

    @XmlElement(namespace = "http://tekup.com/calculator")
    private String operation;

    @XmlElement(namespace = "http://tekup.com/calculator")
    private float a;

    @XmlElement(namespace = "http://tekup.com/calculator")
    private float b;

    public String getOperation() { return operation; }
    public void setOperation(String operation) { this.operation = operation; }
    public float getA() { return a; }
    public void setA(float a) { this.a = a; }
    public float getB() { return b; }
    public void setB(float b) { this.b = b; }
}