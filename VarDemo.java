public class VarDemo {
    public static void main(String[] args) {
        // Using 'var' for local variable type inference (Java 10+)

        // Inferred as int
        var number = 10;
        System.out.println("Number: " + number);

        // Inferred as String
        var message = "Hello, Java!";
        System.out.println("Message: " + message);

        // Inferred as double
        var pi = 3.14159;
        System.out.println("Pi: " + pi);

        // Inferred as ArrayList<String>
        var list = new java.util.ArrayList<String>();
        list.add("Apple");
        list.add("Banana");
        System.out.println("List: " + list);

        // 'var' can only be used for local variables (not fields, method parameters, or return types)
    }
}