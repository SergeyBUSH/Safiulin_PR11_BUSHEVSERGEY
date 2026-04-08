package Pr_4;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PriceCalculatorTest {

    private final PriceCalculator priceCalculator = new PriceCalculator();

    @Test
    public void shouldBeNegativeWhenBikeAndDistanceIs0Km() {
        Integer price = priceCalculator.calculatePrice(TransportType.BIKE,0);
        assertEquals(price,-1);
    }

    @Test
    public void shouldReturn100ForBikeAndDistanceIs10Km() {
        // ваш код
        Integer price = priceCalculator.calculatePrice(TransportType.BIKE,10);
        assertEquals(price,100);
    }

    @Test
    public void shouldBeNegativeWhenBikeAndDistanceIs21Km() {
        Integer price = priceCalculator.calculatePrice(TransportType.BIKE,10);
        assertEquals(price,-2);
    }


    @Test
    public void shouldBeNegativeWhenCarAndDistanceIs0Km() {
        // ваш код
        Integer price = priceCalculator.calculatePrice(TransportType.CAR,0);
        assertEquals(price,-1);
    }

    @Test
    public void shouldBeNegativeWhenCarAndDistanceIs1001Km() {
        // ваш код
        Integer price = priceCalculator.calculatePrice(TransportType.CAR,0);
        assertEquals(price,-2);
    }

    @Test
    public void shouldReturn100ForCarAndDistanceIs1000Km() {
        // ваш код
        Integer price = priceCalculator.calculatePrice(TransportType.CAR,1000);
        assertEquals(price,7000);
    }


    @Test
    public void shouldBeNegativeWhenTruckAndDistanceIs0Km() {
        // ваш код
        Integer price = priceCalculator.calculatePrice(TransportType.TRUCK,0);
        assertEquals(price,-1);
    }

    @Test
    public void shouldReturn5000ForTruckAndDistanceIs1000Km() {
        // ваш код
        Integer price = priceCalculator.calculatePrice(TransportType.TRUCK,1000);
        assertEquals(price,5000);
    }

    @Test
    public void shouldBeNullWhenDroneAndDistanceIs0Km() {
        // ваш код
        Integer price = priceCalculator.calculatePrice(TransportType.DRONE,0);
        Assertions.assertNull(price);
    }
}
