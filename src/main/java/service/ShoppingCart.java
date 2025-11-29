package service;

import model.Food;

public class ShoppingCart {

    private Food[] food;
    public ShoppingCart(Food[] food) {
        this.food = food;
    }
    
    // общая сумма товаров без скидки
    public double sumWithoutDiscounts() {
        double sum = 0.0;
        for (Food food : food) {
            sum = sum + food.getAmount() * food.getPrice(); // сумма = кол-во × цена
        }
        return sum;
    }

    //общая сумма товаров со скидкой
    public double sumWithDiscounts() {
        double sum = 0.0;
        for (Food food : food) {
            double discountPercent = food.getDiscount() / 100; // скидка
            double discountPrice = food.getPrice() * (1 - discountPercent); // цена со скидкой
            sum = sum + food.getAmount() * discountPrice; // суммируем стоимость каждого товара
        }
        return sum;
    }

    // общая сумма вегетарианских продуктов без скидки
    public double sumVegeterianProducts() {
        double sum = 0.0;
        for (Food food : food) {
            if (food.getIsVegetarian()) {
                sum = sum + food.getAmount() * food.getPrice(); // только вегетарианские продукты
            }
        }
        return sum;
    }
}
