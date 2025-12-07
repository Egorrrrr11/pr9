package ru.mirea.egor.pr9.zadanie3;

public class ClassC {
    public static void main(String[] args) {
        ClassC instance = new ClassC(); // Создаем экземпляр класса C
        instance.method1();   // Вызываем метод экземпляра
    }

    public void method1() {
        method2(); // Вызов статического метода
    }

    public static void method2() {
        Circle c = new Circle(5); // Создаем экземпляр Circle с радиусом 5
        System.out.println("What is area " + c.getArea()); // Вывод площади
    }
}