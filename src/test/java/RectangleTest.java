import org.example.srce.Rectangle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Executable;

import static org.junit.jupiter.api.Assertions.*;

public class RectangleTest {
    private Rectangle rectangle;

    @BeforeEach
    void setUp(){
        rectangle = new Rectangle("Тестовый прямоугольник", "Красный", 5.0, 3.0);
    }

    // Test

    @Test
    void testRectangleCreation() {
        assertNotNull(rectangle);
        assertEquals("Тестовый прямоугольник", rectangle.getName());
        assertEquals("Красный", rectangle.getColor());
        assertEquals(5.0, rectangle.getHeight());
        assertEquals(3.0, rectangle.getWidth());
    }

    @Test
    void testConstructorWithZeroWidth() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Rectangle("Оишбка", "Черный", 5.0, 0.0);
        });
        assertTrue(exception.getMessage().contains("Размеры не могут быть меньше или равные нулю!!!"));
    }

    @Test
    void testConstructorWithNegativeWidth() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Rectangle("Ошибка", "Черный", 5.0, -3.0);
        });
        assertTrue((exception.getMessage().contains("Размеры не могут быть меньше или равные нулю!!!")));
    }

    @Test
    void testConstrucotorWithZeroHeight() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Rectangle("Ошибка", "Черный", 0.0, 3.0);
        });
        assertTrue(exception.getMessage().contains("Размеры не могут быть меньше или равные нулю!!!"));
    }

    @Test
    void testConstructorWithNegativeHeight() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Rectangle("Ошибка", "Черный", -5.0, 3.0);
        });
        assertTrue(exception.getMessage().contains("Размеры не могут быть меньше или равные нулю!!!"));
    }

    //==========================

    @Test
    void testGetWidth() {
        assertEquals(3.0, rectangle.getWidth());
    }

    @Test
    void testGetHeight() {
        assertEquals(5.0, rectangle.getHeight());
    }

    //============================

    @Test
    void testGetPerimetr() {
        assertEquals(16, rectangle.getPerimetr());
    }

    @Test
    void testGetArea() {
        assertEquals(15, rectangle.getArea());
    }

    @Test
    void testAreaFoSquare_4x4() {
        Rectangle square = new Rectangle("Квадрат", "Синий", 4.0, 4.0);
        assertEquals(16, square.getArea(), 0.001);
    }

    @Test
    void testPerimetrForSquare_4x4() {
        Rectangle square = new Rectangle("Квадрат", "Синий", 4.0, 4.0);
        assertEquals(16, square.getPerimetr());
    }

    //===========================

    @Test
    void testToStringContainsName() {
        String result = rectangle.toString();
        assertTrue(result.contains("Тестовый прямоугольник"));
    }

    @Test
    void testToStringContainsColor() {
        String result = rectangle.toString();
        assertTrue(result.contains("Красный"));
    }

    @Test
    void testToStringContainsDimension() {
        String result = rectangle.toString();
        assertTrue(result.contains("5.0"));
        assertTrue(result.contains("3.0"));
    }
}
