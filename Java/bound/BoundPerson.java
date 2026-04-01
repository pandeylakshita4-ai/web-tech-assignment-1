package bound;

public class BoundPerson {
    private String name;

    public String getName() { return name; }

    public void setName(String name) {
        System.out.println("Name changed to: " + name);
        this.name = name;
    }
}
