package RefactoringDesignPatterns.Assignment2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MealTest {

    @Test
    void testMealNameIsStoredAndReturned() {
        Meal meal = new Meal("Burger");
        assertEquals("Burger", meal.getName());
    }
}
