public class Main {

  static class MenuItem {
    String name;
    double price;

    MenuItem(String name, double price) {
      this.name = name;
      this.price = price;
    }
  }

  static class Order {
    MenuItem item;
    int quantity;

    Order(MenuItem item, int quantity) {
      this.item = item;
      this.quantity = quantity;
    }

    double getTotalPrice() {
      return item.price * quantity;
    }
  }

  static class Restaurant {
    String name;

    Restaurant(String name) {
      this.name = name;
    }
  }

  public static void main(String[] args) {

    Restaurant restaurant = new Restaurant("Simple Restaurant");

    MenuItem burger = new MenuItem("Burger", 2500);
    MenuItem pizza = new MenuItem("Pizza", 4500);

    Order order1 = new Order(burger, 2);
    Order order2 = new Order(pizza, 1);

    System.out.println("Restaurant: " + restaurant.name);

    System.out.println("\nOrder 1:");
    System.out.println(burger.name + " x " + order1.quantity);
    System.out.println("Total: " + order1.getTotalPrice());

    System.out.println("\nOrder 2:");
    System.out.println(pizza.name + " x " + order2.quantity);
    System.out.println("Total: " + order2.getTotalPrice());

    if (order1.getTotalPrice() > order2.getTotalPrice()) {
      System.out.println("\nOrder 1 is more expensive");
    } else {
      System.out.println("\nOrder 2 is more expensive");
    }
  }
}

