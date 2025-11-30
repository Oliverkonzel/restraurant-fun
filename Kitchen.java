package RefactoringDesignPatterns.Assignment2;

public class Kitchen {

    public Meal prepare(String mealName) {
        System.out.println("Kitchen is preparing: " + mealName);
        return new Meal(mealName);
    }
}
