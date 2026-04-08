package com.geometry.app;

import com.geometry.core.*;
import com.geometry.utils.*;
import com.geometry.three.*;

public class Main {

    public static void main(String[] args) {

        Cube cube = new Cube(3);
        System.out.println("Объем куба: " + cube.volume());
        System.out.println("Площадь поверхности куба: " + cube.surfaceArea());

        Sphere sphere = new Sphere(2);
        System.out.println("Объем сферы: " + sphere.volume());
        System.out.println("Площадь поверхности сферы: " + sphere.surfaceArea());

        Circle circle = new Circle("Круг", 5);
        Rectangle rectangle = new Rectangle("Прямоугольник",4,6);
        Triangle triangle = new Triangle("Треугольник", 3, 4, 5);

        Shape s1 = new Circle("Фигура1", 7);
        Shape s2 = new Rectangle("Фигура2", 6, 8);

        System.out.println("Сравнение площадей фигур: " + GeometryUtils.compareArea(s1, s2));
        System.out.println("Сравнение периметров фигур: " + GeometryUtils.comparePerimeter(s1, s2));

        System.out.println("Площадь круга равна: " + circle.getArea());
        System.out.println("Периметр круга равен: " + circle.getPerimeter());
        System.out.println("Имя фигуры: " + circle.getName());

        System.out.println("Площадь прямоугольника равна: " + rectangle.getArea());
        System.out.println("Периметр прямоугольника равен: " + rectangle.getPerimeter());
        System.out.println("Имя фигуры: " + rectangle.getName());

        System.out.println("Площадь треугольника равна: " + triangle.getArea());
        System.out.println("Периметр треугольника равен: " + triangle.getPerimeter());
        System.out.println("Имя фигуры: " + triangle.getName());
    }
}