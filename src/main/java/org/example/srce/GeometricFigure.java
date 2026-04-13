package org.example.srce;

public abstract class GeometricFigure {
    protected String name;
    protected String color;

    public GeometricFigure(String name, String color){
        this.name = name;
        this.color = color;
    }

    public abstract double getArea();
    public abstract double getPerimetr();

    @Override
    public String toString() {
        return "Фигура - " + name + " | цвет - " + color;
    }

    public String getName() { return this.name; }
    public String getColor() { return this.color; }
}