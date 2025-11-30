package RefactoringDesignPatterns.Assignment2;

public class ErieFamousRestaurant implements Restaurant {

    private final Kitchen kitchen = new Kitchen();

    @Override
    public OrderReceipt placeOrder(Customer customer, String mealName) {
        System.out.println(customer.getName() + " placed an order for " + mealName + " at Erie Famous Restaurant");
        Meal meal = kitchen.prepare(mealName);
        System.out.println("Meal prepared: " + meal.getName());
        return new OrderReceipt(customer, meal);
    }
}
