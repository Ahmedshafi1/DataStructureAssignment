package dataStracture;

public class main {

    public static void main(String[] args) {
            Product product1 = new Product("P1", "Gaari", 30000, 10);
            Product product2 = new Product("P1", "Moto Bajaj", 1500, 15);

            System.out.println("Product Name: " + product1.name);
            System.out.println("Original Price: $" + product1.price);
            System.out.println(" Discount: " +product1.discount +"%" );
            System.out.println("Price After   Discount " +"$" + product1.priceAfterDiscount());
            System.out.println("Final Price  (with 5% VAT): $" + product1.finalPrice());


            System.out.println("-----------------------------------");

            System.out.println("Product Name: " + product2.name);
            System.out.println("Original Price: $" + product2.price);
            System.out.println( "Discount:"+product2.discount + "% ");
            System.out.println("Price After " +  "$" + product2.priceAfterDiscount());
            System.out.println("Final Price (with 5% VAT): $" + product2.finalPrice());
        }
    }


