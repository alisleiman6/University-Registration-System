public class Person {
    protected String name;
    protected int id;

    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getID() {
        return id;
    }

    public void displayInfo() {
        System.out.println("Name " + name + " ID Numer: " + id);
    }
}
