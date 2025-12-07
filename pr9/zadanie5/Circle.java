package ru.mirea.egor.pr9.zadanie5;

public class Circle {
    private double radius; // Радиус круга.

    // Конструктор класса Circle.
    public Circle(double radius) {
        this.radius = radius;
    }

    // Метод для получения площади круга.
    public double getArea() {
        return Math.PI * radius * radius; // Площадь = π * r².
    }
}