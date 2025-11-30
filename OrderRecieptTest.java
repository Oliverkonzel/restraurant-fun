package RefactoringDesignPatterns.Assignment2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderReceiptTest {

    @Test
    void testGetters() {
        Customer customer = new Customer("Oliver", new Phone("1234567890"));
        Meal meal = new Meal("Soup");

        OrderReceipt receipt = new OrderReceipt(customer, meal);

        assertSame(customer, receipt.getCustomer());
        assertSame(meal, receipt.getMeal());
    }
}
