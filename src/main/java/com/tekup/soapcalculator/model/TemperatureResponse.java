package com.tekup.soapcalculator.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "TemperatureResponse", namespace = "http://tekup.com/temperature")
@XmlAccessorType(XmlAccessType.FIELD)
public class TemperatureResponse {

    @XmlElement(namespace = "http://tekup.com/temperature")
    private float result;

    public float getResult() { return result; }
    public void setResult(float result) { this.result = result; }
}