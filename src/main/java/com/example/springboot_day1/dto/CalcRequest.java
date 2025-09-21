package com.example.springboot_day1.dto;

public class CalcRequest {
    private  double a;
    private  double b;

    public CalcRequest(){}

    public CalcRequest(double a, double b){
        this.a = a;
        this.b = b;
    }

    public double getB() {
        return b;
    }

    public void setB(double b) {
        this.b = b;
    }

    public double getA() {
        return a;
    }

    public void setA(double a) {
        this.a = a;
    }
}
