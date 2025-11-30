package RefactoringDesignPatterns.Assignment2;

public class Phone {

    private final String value;

    public Phone(String value) {
        if (!value.matches("\\d{10}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits");
        }
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
