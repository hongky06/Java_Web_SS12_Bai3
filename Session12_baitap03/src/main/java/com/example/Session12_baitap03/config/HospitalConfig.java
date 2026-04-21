package com.example.Session12_baitap03.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class HospitalConfig {
    @Value("Bệnh viêện đa khoa quốc tế")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hotline;

    @PostConstruct
    public void init() {
        System.out.println("Hospital Name: " + hospitalName);
        System.out.println("Hotline: " + hotline);
    }
}