package com.saher.booking;

import booking.PriceCalculator;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class PriceCalculatorTest {

    private final PriceCalculator calculator = new PriceCalculator();

    @Test
    public void totalPriceMultipliesNightsByPrice() {
        assertEquals(calculator.totalPrice(3, 100), 300);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void zeroNightsIsRejected() {
        calculator.totalPrice(0, 100);
    }
}