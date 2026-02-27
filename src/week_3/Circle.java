/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week_3;

/**
 *
 * @author HAAFIZ
 */
public class Circle {
    private double radius;
    private String color;
    
    public Circle() { // 1st (default) constructor
        radius = 1.0;
        color = "red";
    }
    
    public Circle(double r) { // 2nd constructor
        this.radius = r;
        color = "red";
    }
    
    public Circle(double r, String color) { // 2nd constructor
        this.radius = r;
        this.color = color;
    }
    
    
    public double getRadius() {
        return radius;
    }
    
    public double getArea() {
        return radius * radius * Math.PI;
    }
    
    public String toString() {
        return "Circle[radius=" + radius + " color=" + color + "]";
    }
    
    public String getColor(){
        return color;
    }
    
    public void setColor(String color){
        this.color = color;
    }
}
