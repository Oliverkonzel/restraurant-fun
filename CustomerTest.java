package RefactoringDesignPatterns.Assignment2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class CustomerTest {

    @Test
    void testGetters() {
        Phone phone = new Phone("1234567890");
        Customer customer = new Customer("Oliver", phone);

        assertEquals("Oliver", customer.getName());
        assertSame(phone, customer.getPhone());
    }

    @Test
    void testEatPrintsExpectedMessage() {
        Phone phone = new Phone("1234567890");
        Customer customer = new Customer("Oliver", phone);
        Meal meal = new Meal("Pasta");

        PrintStream originalOut = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        System.setOut(new PrintStream(baos));

        try {
            customer.eat(meal);
        } finally {
            System.setOut(originalOut);
        }

        String output = baos.toString().trim();
        assertEquals("Oliver is eating: Pasta", output);
    }
}
