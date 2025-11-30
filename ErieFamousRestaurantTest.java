package RefactoringDesignPatterns.Assignment2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class ErieFamousRestaurantTest {

    @Test
    void testPlaceOrderReturnsReceiptWithCustomerAndMeal() {
        Customer customer = new Customer("Oliver", new Phone("1234567890"));
        Restaurant restaurant = new ErieFamousRestaurant();

        PrintStream originalOut = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        System.setOut(new PrintStream(baos));

        OrderReceipt receipt;
        try {
            receipt = restaurant.placeOrder(customer, "Pizza");
        } finally {
            System.setOut(originalOut);
        }

        assertNotNull(receipt);
        assertSame(customer, receipt.getCustomer());
        assertNotNull(receipt.getMeal());
        assertEquals("Pizza", receipt.getMeal().getName());

        String output = baos.toString();
        assertTrue(output.contains("placed an order for Pizza"));
        assertTrue(output.contains("Kitchen is preparing: Pizza"));
        assertTrue(output.contains("Meal prepared: Pizza"));
    }
}
