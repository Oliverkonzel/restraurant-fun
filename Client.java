package RefactoringDesignPatterns.Assignment2;

public class Client {

    public static void main(String[] args) {

        Customer customer = new Customer("Oliver", new Phone("8145042463"));

        Restaurant restaurant = new ErieFamousRestaurant();

        OrderReceipt receipt = restaurant.placeOrder(customer, "Pasta");

        customer.eat(receipt.getMeal());
    }
}