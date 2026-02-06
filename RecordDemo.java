public class RecordDemo {
    // Define a record named Person
    public record Person(String name, int age) {}

    public static void main(String[] args) {
        // Create an instance of the Person record
        Person person = new Person("Alice", 30);

        // Use the record
        System.out.println("Name: " + person.name());
        System.out.println("Age: " + person.age());

        System.out.println("Person toString(): " + person.toString());
        System.out.println("Person hashCode(): " + person.hashCode());

        // Demonstrate immutability (the following line would cause a compilation error if uncommented)
        // person.name = "Bob"; // Error: Cannot assign a value to final variable 'name'
    }
}