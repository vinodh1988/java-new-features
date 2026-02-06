# Java Features Upgrade
## Sealed Classes in Java

Sealed classes, introduced in Java 17, allow you to control which other classes or interfaces may extend or implement them. This feature enhances encapsulation and provides a more declarative way to restrict class hierarchies.

### Syntax

```java
public sealed class Shape permits Circle, Rectangle, Square {
    // class body
}

public final class Circle extends Shape { }
public final class Rectangle extends Shape { }
public non-sealed class Square extends Shape { }
```

- `sealed`: Declares the class as sealed.
- `permits`: Lists the permitted subclasses.
- `final`: The subclass cannot be extended further.
- `non-sealed`: The subclass can be extended without restrictions.

### Key Points

- All permitted subclasses must be in the same module (or package if not modular).
- Each permitted subclass must explicitly declare itself as `final`, `sealed`, or `non-sealed`.
- Sealed classes help model restricted hierarchies, such as algebraic data types.

### Benefits

- Improved code safety and maintainability.
- Enables exhaustive pattern matching in future Java versions.
- Clearer intent for API designers.

### Example Use Case

```java
public sealed interface Result permits Success, Failure { }

public final class Success implements Result { }
public final class Failure implements Result { }
```

This ensures only `Success` and `Failure` can implement `Result`.

### References

- [Official Java Documentation: Sealed Classes](https://docs.oracle.com/en/java/javase/17/language/sealed-classes-and-interfaces.html)
- [JEP 409: Sealed Classes](https://openjdk.org/jeps/409)

## Records in Java

Records, introduced in Java 14 as a preview and standardized in Java 16, provide a concise way to declare classes that are transparent holders for shallowly immutable data.

### Syntax

```java
public record Point(int x, int y) { }
```

This automatically generates:
- A final class with `x` and `y` fields
- A canonical constructor
- `equals()`, `hashCode()`, and `toString()` methods
- Accessor methods (`x()` and `y()`)

### Key Points

- Records are implicitly `final` and cannot be extended.
- All fields are `private` and `final`.
- Records cannot explicitly extend other classes but can implement interfaces.
- You can add static fields, static methods, and instance methods.
- Compact constructors can be used for validation or normalization.

### Example

```java
public record Person(String name, int age) {
    public Person {
        if (age < 0) throw new IllegalArgumentException("Age cannot be negative");
    }
}
```

### Benefits

- Reduces boilerplate code for data carriers.
- Ensures immutability and thread-safety by default.
- Improves readability and maintainability.

### Use Cases

- Value objects
- Data transfer objects (DTOs)
- Simple immutable data carriers

### References

- [Official Java Documentation: Records](https://docs.oracle.com/en/java/javase/16/language/records.html)
- [JEP 395: Records](https://openjdk.org/jeps/395)

## Type Inference and the `var` Keyword

Type inference with the `var` keyword, introduced in Java 10, allows local variable types to be inferred by the compiler, reducing verbosity while maintaining strong typing.

### Syntax

```java
var message = "Hello, Java!";
var count = 10;
var list = new ArrayList<String>();
```

- The type of the variable is inferred from the initializer expression.
- `var` can only be used for local variables (inside methods, loops, or blocks).

### Key Points

- The variable must be initialized at the point of declaration.
- The inferred type is final and cannot change.
- Improves code readability by reducing redundancy, especially with generic types.
- Does not make Java dynamically typed—types are still checked at compile time.

### Limitations

- Cannot be used for method parameters, return types, fields, or without an initializer.
- Overuse can reduce code clarity if the type is not obvious from the context.

### Example

```java
var numbers = List.of(1, 2, 3, 4);
for (var number : numbers) {
    System.out.println(number);
}
```

### Benefits

- Reduces boilerplate code.
- Makes code more concise, especially with generics and complex types.
- Encourages descriptive variable names.

### References

- [Official Java Documentation: Local Variable Type Inference](https://docs.oracle.com/en/java/javase/10/language/local-variable-type-inference.html)
- [JEP 286: Local-Variable Type Inference](https://openjdk.org/jeps/286)

## Pattern Matching for `instanceof`

Pattern matching for the `instanceof` operator, introduced in Java 16, simplifies type checks and casting by allowing you to test and cast in a single, concise expression.

### Syntax

```java
if (obj instanceof String s) {
    System.out.println("String length: " + s.length());
}
```

- The variable `s` is automatically cast to `String` if the check passes.

### Key Points

- Reduces boilerplate by eliminating the need for explicit casting after `instanceof`.
- The pattern variable (`s` in the example) is only in scope within the `if` block.
- Works with all reference types.

### Example

```java
Object obj = "Hello, world!";
if (obj instanceof String str) {
    System.out.println(str.toUpperCase());
}
```

### Benefits

- Improves code readability and safety.
- Reduces repetitive casting code.
- Encourages more expressive and concise type checks.

### References

- [Official Java Documentation: Pattern Matching for instanceof](https://docs.oracle.com/en/java/javase/16/language/pattern-matching-instanceof-operator.html)
- [JEP 394: Pattern Matching for instanceof](https://openjdk.org/jeps/394)

## Enhanced `switch` Expressions in Java

Enhanced `switch` expressions, introduced in Java 12 as a preview and standardized in Java 14, provide a more flexible and concise way to use the `switch` statement, supporting both statement and expression forms.

### Syntax

```java
// Switch as an expression
int day = 3;
String dayType = switch (day) {
    case 1, 7 -> "Weekend";
    case 2, 3, 4, 5, 6 -> "Weekday";
    default -> throw new IllegalArgumentException("Invalid day: " + day);
};
```

- Arrow (`->`) syntax replaces `:` for case bodies.
- Multiple labels per case are supported.
- The `yield` keyword can be used to return a value from a block.

### Key Points

- Switch can now return a value, making it usable as an expression.
- No fall-through between cases unless explicitly coded.
- Supports both traditional and new syntax.
- Improves readability and reduces boilerplate.

### Example

```java
String result = switch (status) {
    case "SUCCESS" -> "Operation completed";
    case "FAILURE" -> "Operation failed";
    case "PENDING" -> "Operation pending";
    default -> "Unknown status";
};
```

### Benefits

- More concise and expressive code.
- Eliminates common errors with fall-through.
- Enables exhaustive handling of all cases.

### References

- [Official Java Documentation: Switch Expressions](https://docs.oracle.com/en/java/javase/14/language/switch-expressions.html)
- [JEP 361: Switch Expressions](https://openjdk.org/jeps/361)