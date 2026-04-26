package com.tekup.soapcalculator.config;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.config.annotation.WsConfigurerAdapter;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

@EnableWs
@Configuration
public class WebServiceConfig extends WsConfigurerAdapter {

    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(
            ApplicationContext applicationContext) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(applicationContext);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    // ── Calculator ──────────────────────────────────────────
    @Bean(name = "calculator")
    public DefaultWsdl11Definition calculatorWsdl(XsdSchema calculatorSchema) {
        DefaultWsdl11Definition definition = new DefaultWsdl11Definition();
        definition.setPortTypeName("CalculatorPort");
        definition.setLocationUri("/ws");
        definition.setTargetNamespace("http://tekup.com/calculator");
        definition.setSchema(calculatorSchema);
        return definition;
    }

    @Bean
    public XsdSchema calculatorSchema() {
        return new SimpleXsdSchema(new ClassPathResource("calculator.xsd"));
    }

    // ── Temperature ─────────────────────────────────────────
    @Bean(name = "temperature")
    public DefaultWsdl11Definition temperatureWsdl(XsdSchema temperatureSchema) {
        DefaultWsdl11Definition definition = new DefaultWsdl11Definition();
        definition.setPortTypeName("TemperaturePort");
        definition.setLocationUri("/ws");
        definition.setTargetNamespace("http://tekup.com/temperature");
        definition.setSchema(temperatureSchema);
        return definition;
    }

    @Bean
    public XsdSchema temperatureSchema() {
        return new SimpleXsdSchema(new ClassPathResource("temperature.xsd"));
    }
}