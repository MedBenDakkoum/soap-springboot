package com.tekup.soapcalculator.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "TemperatureRequest", namespace = "http://tekup.com/temperature")
@XmlAccessorType(XmlAccessType.FIELD)
public class TemperatureRequest {

    @XmlElement(namespace = "http://tekup.com/temperature")
    private String operation;

    @XmlElement(namespace = "http://tekup.com/temperature")
    private float value;

    public String getOperation() { return operation; }
    public void setOperation(String operation) { this.operation = operation; }
    public float getValue() { return value; }
    public void setValue(float value) { this.value = value; }
}