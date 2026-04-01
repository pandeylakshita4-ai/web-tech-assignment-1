package constrained;

public class ConstrainedPerson {
    private int age;

    public int getAge() { return age; }

    public void setAge(int age) {
        if(age < 18) {
            System.out.println("Age must be >= 18");
        } else {
            this.age = age;
        }
    }
}
