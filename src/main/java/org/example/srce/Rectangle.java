package org.example.srce;

public class Rectangle extends GeometricFigure{
    private double height;
    private double width;

    public Rectangle(String name, String color, Double height, Double width){
        super(name, color);

        if (height == null || width == null){
            throw new IllegalArgumentException("Размеры не могут быть null!!!");
        } else if (height <= 0 || width <= 0) {
            throw new IllegalArgumentException("Размеры не могут быть меньше или равные нулю!!!");
        }

        this.height = height;
        this.width = width;
    }

    public double getWidth(){ return  width; }
    public double getHeight(){ return height; }

    @Override
    public double getArea() { return height * width; }

    @Override
    public double getPerimetr() {return 2 * (height + width); }

    @Override
    public String toString() {
        return super.toString() + " | высота - " + height + " | ширина - " + width;
    }
}