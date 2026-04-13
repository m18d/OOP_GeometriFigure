package org.example;

import org.example.srce.GeometricFigure;
import org.example.srce.Rectangle;
import org.example.srce.Square;
import org.example.srce.Triangle;

public class Main {
    static void main() {
        GeometricFigure[] figures = new GeometricFigure[3];
        figures[0] = new Rectangle("Прямик", "Зеленый", 25.0, 20.0);
        figures[1] = new Square("Квадрацикл", "Красный", 5.0);
        figures[2] = new Triangle("Трехсторонник", ":Желтый", 4.25, 5.0, 3.0);

        for (GeometricFigure fig : figures){
            System.out.println(fig);
        }
    }
}
