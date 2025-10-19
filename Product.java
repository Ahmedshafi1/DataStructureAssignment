package dataStracture;

public class Product {
    String id;
    String name;
    double price;
    double discount;

    public Product(String i, String n, double p, double d) {
        id = i;
        name = n;
        price = p;
        discount = d;
    }

    public double priceAfterDiscount() {
        double discountAmount = price * discount / 100;
        return price - discountAmount;
    }

    public double finalPrice() {
        double priceWithDiscount = priceAfterDiscount();
        double vat = priceWithDiscount * 5 / 100;
        return priceWithDiscount + vat;
    }
}
