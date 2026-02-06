public class Instanceof {
    public static void main(String[] args) {
        Object[] objects = { "Hello", 123, 45.67, null, new StringBuilder("World") };

        for (Object obj : objects) {
            // Pattern matching with instanceof (Java 16+)
            if (obj instanceof String s) {
                System.out.println("String value (length " + s.length() + "): " + s);
            } else if (obj instanceof Integer i) {
                System.out.println("Integer value (squared): " + (i * i));
            } else if (obj instanceof Double d) {
                System.out.println("Double value (half): " + (d / 2));
            } else if (obj instanceof StringBuilder sb) {
                System.out.println("StringBuilder value (reversed): " + sb.reverse());
            } else if (obj == null) {
                System.out.println("Null value encountered.");
            } else {
                System.out.println("Unknown type: " + obj);
            }
        }
    }
}