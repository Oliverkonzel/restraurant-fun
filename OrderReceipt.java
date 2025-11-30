package RefactoringDesignPatterns.Assignment2;

public class OrderReceipt {

    private final Customer customer;
    private final Meal meal;

    public OrderReceipt(Customer customer, Meal meal) {
        this.customer = customer;
        this.meal = meal;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Meal getMeal() {
        return meal;
    }
}
