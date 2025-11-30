package RefactoringDesignPatterns.Assignment2;

public class Customer {

    private final String name;
    private final Phone phone;

    public Customer(String name, Phone phone) {
        this.name = name;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public Phone getPhone() {
        return phone;
    }

    public void eat(Meal meal) {
        System.out.println(name + " is eating: " + meal.getName());
    }
}
