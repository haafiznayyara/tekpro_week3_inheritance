/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week_3;

/**
 *
 * @author HAAFIZ
 */
public class Cylinder extends Circle{
    private double height; // private variable
    
    public Cylinder() {
        super(); // call superclass no-arg constructor Circle()
        this.height = 1.0;
    }
    
    public Cylinder(double height) {
        super(); // call superclass no-arg constructor Circle()
        this.height = height;
    }
    
    public Cylinder(double radius, double height) {
        super(radius); // call superclass constructor Circle(radius)
        this.height = height;
    }
    
    //  saya membuat constructor baru dengan 3 parameter
    public Cylinder(double radius, double height, String color){
        super(radius, color);
        this.height = height;
    }
    

    public double getHeight() {
        return height;
    }
    
    public double getVolume() {
        return super.getArea() * height;
    }
    
    @Override
    public double getArea(){
        return 2 * Math.PI * super.getRadius() * height + 2 * super.getArea();
    }
    
    @Override
    public String toString() {
        return "Cylinder: subclass of " + super.toString() + " height=" + height;
    }
}
