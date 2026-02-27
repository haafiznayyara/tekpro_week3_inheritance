/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor_2;

/**
 *
 * @author HAAFIZ
 */
public class Test {
    public static void main(String[] args) {
        Shape kotak = new Shape("kuning", true);
        System.out.println(kotak.toString());
        
        Circle c1 = new Circle(1.0, "purple", false);
        System.out.println(c1.toString());
        
        Rectangle r1 = new Rectangle(5.0, 4.0, "blue", true);
        System.out.println(r1.toString());
        
        Square s1 = new Square(5.0);
        System.out.println(s1.toString());
        System.out.println(s1.getArea());
        System.out.println(s1.getPerimeter());
        
    }
}
