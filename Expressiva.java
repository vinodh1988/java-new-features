public class Expressiva {
    public static void main(String[] args) {
        int day = 3;
        String dayType;

        // Traditional switch (before Java 12)
        switch (day) {
            case 1:
            case 7:
                dayType = "Weekend";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                dayType = "Weekday";
                break;
            default:
                dayType = "Invalid";
        }
        System.out.println("Traditional: " + dayType);

        // Switch expression (Java 12+ preview, Java 14+ standard)
        dayType = switch (day) {
            case 1, 7 -> "Weekend";
            case 2, 3, 4, 5, 6 -> "Weekday";
            default -> "Invalid";
        };
        System.out.println("Switch Expression: " + dayType);

        // Switch expression with yield (Java 13+ preview, Java 14+ standard)
        dayType = switch (day) {
            case 1, 7 -> "Weekend";
            case 2, 3, 4, 5, 6 -> "Weekday";
            default -> {
                String result = "Invalid";
                yield result;
            }
        };
        System.out.println("Switch Expression with yield: " + dayType);

        // Switch with pattern matching (Java 17 preview, not standard yet)
        Object obj = "Hello";
        String result = switch (obj) {
            case Integer i -> "Integer: " + i;
            case String s -> "String: " + s;
            default -> "Other type";
        };
        System.out.println("Pattern Matching: " + result);
    }
}