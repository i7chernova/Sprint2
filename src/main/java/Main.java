import model.Apple;
import model.Food;
import model.Meat;
import model.constants.Colour;
import service.ShoppingCart;

public class Main {

    public static void main(String[] args) {

        Meat meat = new Meat(5, 100);          // Мясо 5 кг по 100 руб/кг
        Apple redApples = new Apple(10, 50, Colour.RED);      // Красные яблоки 10 кг по 50 руб/кг
        Apple greenApples = new Apple(8, 60, Colour.GREEN);   // Зелёные яблоки 8 кг по 60 руб/кг

        Food[] products = {meat, redApples, greenApples};
        ShoppingCart cart = new ShoppingCart(products);

        // Выводим суммы покупок
        System.out.println("Общая сумма товаров без скидки: " + cart.sumWithoutDiscounts());
        System.out.println("Общая сумма товаров со скидкой: " + cart.sumWithDiscounts());
        System.out.println("Сумма всех вегетарианских продуктов без скидки: " + cart.sumVegeterianProducts());
    }
}