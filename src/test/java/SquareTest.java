import org.example.srce.GeometricFigure;
import org.example.srce.Rectangle;
import org.example.srce.Square;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SquareTest {
    private Square square;

    @BeforeEach
    void setUp(){
        square = new Square("Тестовый квадрат", "Синий", 10.0);
    }

    @Test
    void testSquareCreate() {
        assertNotNull(square);
        assertEquals("Тестовый квадрат", square.getName());
        assertEquals("Синий", square.getColor());
        assertEquals(10.0, square.getHeight());
        assertEquals(10.0, square.getWidth());
    }

    @Test
    void testConstructorWithZeroSide() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Square("Ошибка", "Черный", 0.0);
        });
        assertTrue(exception.getMessage().contains("Размеры не могут быть меньше или равные нулю!!!"));
    }

    @Test
    void testConstructorWithNegativeSide() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Square("Ошибка", "Черный", -10.0);
        });
        assertTrue(exception.getMessage().contains("Размеры не могут быть меньше или равные нулю!!!"));
    }

    //=====================

    @Test
    void testSquareIsRectangle() {
        assertTrue(square instanceof Rectangle);
        assertTrue(square instanceof GeometricFigure);
    }

    @Test
    void testGetArea() {
        assertEquals(100.0, square.getArea());
    }

    @Test
    void testGetPerimentr() {
        assertEquals(40.0, square.getPerimetr());
    }

    @Test
    void testAreaForSquare_11x11() {
        Square bigSquare = new Square("Тестовый", "Черный", 11.0);
        assertEquals(121.0, bigSquare.getArea(), 0.001);
    }

    @Test
    void testPerimetrForSquare_11x11() {
        Square bigSquare = new Square("Тестовый", "Черный", 11.0);
        assertEquals(44.0, bigSquare.getPerimetr(), 0.001);
    }

    //==============================

    @Test
    void testContainsName() {
        String result = square.toString();
        assertTrue(result.contains("Тестовый квадрат"));
    }

    @Test
    void testContainsColor() {
        String result = square.toString();
        assertTrue(result.contains("Синий"));
    }

    @Test
    void testContainsSide() {
        String result = square.toString();
        assertTrue(result.contains("сторона квадрата равна - 10.0"));
    }
}
