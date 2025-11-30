package RefactoringDesignPatterns.Assignment2;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class ClientTest {

    @Test
    void testMainExecutesWithoutErrors() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        System.setOut(new PrintStream(baos));

        try {
            Client.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        String output = baos.toString();
        assertTrue(output.contains("placed an order for Pasta"));
        assertTrue(output.contains("Kitchen is preparing: Pasta"));
        assertTrue(output.contains("Meal prepared: Pasta"));
        assertTrue(output.contains("Oliver is eating: Pasta"));
    }
}
