/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shape;

/**
 *
 * @author Ammar Arifin
 */
public class Main {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);

        System.out.println("Area of Circle: " + circle.getArea());
        ((Drawable) circle).draw();

        System.out.println("Area of Rectangle: " + rectangle.getArea());
        ((Drawable) rectangle).draw();
    }
}