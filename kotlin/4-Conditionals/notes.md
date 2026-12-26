In Kotlin, conditions are primarily handled using `if` expressions (which can return values) and `when` statements (a more powerful replacement for `if-else if` chains).

### 1. `if` Expression
The `if` keyword controls execution based on a boolean condition. Unlike Java, it can be used as an expression (returns a value).

```kotlin
val age = 20

// Standard usage
if (age >= 18) {
    println("Adult")
} else {
    println("Minor")
}

// As an expression (returning a value)
val status = if (age >= 18) "Adult" else "Minor"
```

### 2. `when` Expression
The `when` keyword is a smarter replacement for `if-else if-else`. It can check various conditions, ranges, and types.

```kotlin
val x = 3

when (x) {
    1 -> println("One")
    2, 3 -> println("Two or Three") // Multiple values
    in 4..10 -> println("Between 4 and 10") // Range check
    !in 11..20 -> println("Not between 11 and 20") // Negated range
    is String -> println("Is a string") // Type check (smart cast)
    else -> println("Unknown") // Default case
}
```

### 3. `in` and `!in` Operators
These are used within `when` (and can be used standalone) to check membership or ranges.

```kotlin
val number = 5
if (number in 1..10) {
    println("Small number")
}

if (number !in 11..20) {
    println("Not in the middle range")
}
```

### 4. Boolean Checks
Kotlin does not have a specific keyword like `unless` (found in Kotlin script or Ruby), so you simply negate the condition with `!`.

### Summary Table

| Keyword/Operator | Usage | Example |
| :--- | :--- | :--- |
| `if` | Standard conditional branch | `if (x > 0) ...` |
| `else` | Fallback for `if` | `else ...` |
| `when` | Multi-way branching | `when (x) { ... }` |
| `in` | Check range or collection membership | `x in 1..10` |
| `!in` | Negated range/membership check | `x !in 1..10` |
| `is` | Type check (smart cast) | `x is String` |
| `!is` | Negated type check | `x !is String` |
| `else` | Fallback for `when` | `else -> ...` |

### Example: Combining them
```kotlin
fun checkValue(value: Any) {
    when {
        value is Int && value > 0 -> println("Positive Int")
        value !is Number -> println("Not a number")
        value in 100..200 -> println("In range 100-200")
        else -> println("Other")
    }
}
```
