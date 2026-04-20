package com.example;

public class Sphere {
    public double calcSurface(double radius){
        double surface = 4*Math.PI*Math.pow(radius,2);

        return surface;
    }
    public double calcVolume(double radius){
        double volume = (4*Math.pow(radius, 3)*Math.PI)/3;
        return volume;
    }
}
