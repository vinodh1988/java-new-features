public class InstanceOf2 {
    public static void main(String[] args) {
        Object[] values = { "hello", 123, 45.6, null, new StringBuilder("world") };

        for (Object value : values) {
            switch (value) {
                case String s -> System.out.println("String: " + s.toUpperCase());
                case Integer i -> System.out.println("Integer: " + (i + 10));
                case Double d -> System.out.println("Double: " + (d * 2));
                case StringBuilder sb -> System.out.println("StringBuilder: " + sb.reverse());
                case null -> System.out.println("Null value");
                default -> System.out.println("Unknown type");
            }
        }
    }
}