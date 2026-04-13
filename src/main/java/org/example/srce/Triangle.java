package org.example.srce;

public class Triangle extends GeometricFigure{
    private double side_one;
    private double side_two;
    private double side_tree;

    public Triangle (String name, String color, Double sideA, Double sideB, Double sideC){
        super(name, color);

        if (sideA == null || sideB == null || sideC == null){
            throw new IllegalArgumentException("Ни одна сторона не должна иметь null");
        }

        if (sideA <= 0){
            throw new IllegalArgumentException("Сторона А должна быть больше 0");
        } else if (sideB <= 0) {
            throw new IllegalArgumentException("Сторона B должна быть больше 0");
        } else if (sideC <= 0) {
            throw new IllegalArgumentException("Сторона C должна быть больше 0");
        }

        if (sideA + sideB <= sideC){
            throw new IllegalArgumentException(
                    String.format("Треугольника не существует: %.2f + %.2f <= %.2f", sideA, sideB, sideC)
            );
        } else if (sideA + sideC <= sideB) {
            throw new IllegalArgumentException(
                    String.format("Треугольника не существует: %.2f + %.2f <= %.2f", sideA, sideC, sideB)
            );
        } else if (sideB + sideC <= sideA) {
            throw new IllegalArgumentException(
                    String.format("Треугольника не существует: %.2f + %.2f <= %.2f", sideB, sideC, sideA)
            );
        }

        this.side_one = sideA;
        this.side_two = sideB;
        this.side_tree = sideC;
    }

    @Override
    public double getArea() {
        double p = getPerimetr() / 2;
        // S = √(p × (p - a) × (p - b) × (p - c)) - формула Герона
        return Math.sqrt(p * (p - side_one) * (p - side_two) * (p - side_tree));
    }

    @Override
    public double getPerimetr(){
        return side_one + side_two + side_tree;
    }

    @Override
    public String toString() {
        return super.toString() + " | сторона первая - " + side_one + " | сторона вторая - " + side_two +
                " | сторона третья - " + side_tree;
    }
}