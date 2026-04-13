package org.example.srce;

public class Square extends Rectangle{
    public Square (String name, String color, double side){
        super(name, color, side, side);
    }

    @Override
    public String toString(){
        return super.toString() + " | сторона квадрата равна - " + getWidth();
    }
}