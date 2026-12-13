package booking;

public class PriceCalculator {

    public int totalPrice(int nights, int pricePerNight) {
        if (nights <= 0) {
            throw new IllegalArgumentException("Nights must be positive");
        }
        if (pricePerNight < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        return nights * pricePerNight;
    }
}