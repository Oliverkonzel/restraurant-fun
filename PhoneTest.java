package RefactoringDesignPatterns.Assignment2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PhoneTest {

    @Test
    void testValidPhoneNumberIsAccepted() {
        Phone phone = new Phone("1234567890");
        assertEquals("1234567890", phone.getValue());
    }

    @Test
    void testShortPhoneNumberThrowsException() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new Phone("12345")
        );
        assertEquals("Phone number must be 10 digits", ex.getMessage());
    }

    @Test
    void testPhoneNumberWithNonDigitsThrowsException() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new Phone("12345abcde")
        );
        assertEquals("Phone number must be 10 digits", ex.getMessage());
    }
}
