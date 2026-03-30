package kris.dev.lpa;

import java.util.ArrayList;

record OrderItem(int quantity, ProductForSale product){}

public class Store {

    private static ArrayList<ProductForSale> storeProuducts = new ArrayList<>();

    static void main(String[] args) {
        storeProuducts.add(new ArtObject("Oil painting", 1350, "Impressionistic work by ABF painted in 2010."));

        storeProuducts.add(new ArtObject("Sculpture", 2000, "Bronze work by JKF, produced in 1950."));

        storeProuducts.add(new Furniture("Desk", 200, "Mahogany Desk"));

        storeProuducts.add(new Furniture("Lamp", 100, "Tiffany Lamp with Hummingbirds"));
        listProducts();

        System.out.println("\nOrder 1");
        var order1 = new ArrayList<OrderItem>();
        addItemToOrder(order1, 1, 2);
        addItemToOrder(order1, 0, 1);
        printOrder(order1);

        System.out.println("\nOrder 2");
        var order2 = new ArrayList<OrderItem>();
        addItemToOrder(order2, 3, 5);
        addItemToOrder(order2, 0, 1);
        addItemToOrder(order2, 2, 1);
        printOrder(order2);
    }

    public static void listProducts() {
        for (var item : storeProuducts){
            System.out.println("-".repeat(30));
            item.showDetails();
        }
    }


    public static void addItemToOrder(ArrayList<OrderItem> order, int orderIndex, int quantity) {
        order.add(new OrderItem(quantity, storeProuducts.get(orderIndex)));
    }

    public static void printOrder(ArrayList<OrderItem> order) {
        double salesTotal = 0;
        for(var item : order){
            item.product().printPricedItem(item.quantity());
            salesTotal += item.product().getSalesPrice(item.quantity());
        }
        System.out.printf("Sales Total = $%6.2f %n", salesTotal);
    }
}
