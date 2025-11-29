package model;

import model.constants.Colour;
import model.constants.Discount;

public class Apple extends Food {
    private String colour;

    public Apple(int amount, double price, String colour) {
        super.setAmount(amount);
        super.setPrice(price);
        super.setIsVegetarian(true);
        this.colour = colour;
    }

    @Override
    public double getDiscount() {
        if (Colour.RED.equals(colour)) {
            return Discount.APPLE_RED;
        }
        return 0;
    }
}
