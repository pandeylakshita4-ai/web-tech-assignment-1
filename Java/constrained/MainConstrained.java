package constrained;

public class MainConstrained {
    public static void main(String[] args) {
        ConstrainedPerson p = new ConstrainedPerson();

        p.setAge(16); // invalid
        p.setAge(21); // valid

        System.out.println("Final Age: " + p.getAge());
    }
}
