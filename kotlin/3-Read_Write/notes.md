# Kotlin I/O Cheatsheet: Standard Input & Output

---

## 1. The Big Picture

Kotlin (JVM) doesn't have its own print functions. It delegates to `java.lang.System.out` and `java.lang.System.in`.

| Function | Package | Delegates to |
|---|---|---|
| `print()` | `kotlin.io` | `System.out.print()` |
| `println()` | `kotlin.io` | `System.out.print()` + newline |
| `readln()` | `kotlin.io` | `System.in` via `BufferedReader` |
| `readlnOrNull()` | `kotlin.io` | same as above, but nullable |
| `readLine()` | `kotlin.io` | `System.in` via `BufferedReader` |

---

## 2. `print` vs `println`

| | `print()` | `println()` |
|---|---|---|
| **Appends newline?** | No | Yes (`\n`) |
| **Returns** | `Unit` | `Unit` |
| **Typical use** | Prompts, progress | Final output, each line |
| **Flush behavior** | No auto-flush | No auto-flush (buffered) |

```kotlin
print("Enter name: ")   // no newline after the prompt
val name = readln()
println("Hello, $name!") // newline after greeting
```

---

## 3. `readln()` vs `readlnOrNull()` vs `readLine()`

| | `readln()` | `readlnOrNull()` | `readLine()` |
|---|---|---|---|
| **Since** | Kotlin 1.6 (stable) | Kotlin 1.6 (stable) | Kotlin 1.0 |
| **Return type** | `String` (non-null) | `String?` | `String?` |
| **At EOF** | throws `NoSuchElementException` | returns `null` | returns `null` |
| **Empty line** | returns `""` | returns `""` | returns `""` |
| **Null-safety** | never returns null | caller must handle null | caller must handle null |
| **Multiplatform?** | ✅ `kotlin.io` | ✅ `kotlin.io` | ❌ JVM-only |

> **Rule of thumb:** Use `readln()` when EOF is an error. Use `readlnOrNull()` for graceful EOF handling. `readLine()` is legacy, avoid in new code.

---

## 4. `readlnOrNull()` — The Safe Reader

```kotlin
fun main() {
    while (true) {
        val line: String? = readlnOrNull() ?: break   // EOF breaks loop
        if (line.isBlank()) continue
        println("You typed: $line")
    }
}
```

---

## 5. Reading Typed Input Safely

`readln()` always returns a `String`. You must parse:

```kotlin
print("Age: ")
val age = readln().toIntOrNull()   // null on bad input, no crash
    ?: run {
        println("Please enter a valid number")
        return
    }
println("Next year you'll be ${age + 1}")
```

**Never** use `readln().toInt()` without validation on untrusted input.

---

## 6. Reading Multiple Tokens from One Line

```kotlin
print("Enter two numbers: ")
val (a, b) = readln().split(" ").map { it.toInt() }
```

Or with destructuring + defaults:

```kotlin
val (name, age) = readln().split(" ").let {
    it[0] to it.getOrNull(1)?.toIntOrNull() ?: 0
}
```

---

## 7. `print` / `println` Formatting Options

Kotlin has no `printf`. Use:

```kotlin
// String templates
println("Name: $name, Age: $age")

// Kotlin's format() — like printf
println("%s is %d years old".format(name, age))
// or
printf("%5.2f%n", price)   // java.util.Formatter, JVM only
```

---

## 8. Multiplatform Notes

`readln()` / `readlnOrNull()` are in `kotlin.io` and available on all Kotlin targets.

`readLine()` is **JVM-only** — it's a Java interop function, not multiplatform.

---

## 9. Quick Reference Table

| Need | Use |
|---|---|
| Prompt without newline | `print("Enter: ")` |
| Print a line of output | `println("Done")` |
| Read one line, crash on EOF | `readln()` |
| Read one line, handle EOF | `readlnOrNull()` |
| Read an integer safely | `readln().toIntOrNull()` |
| Read an integer, fail loudly | `readln().toInt()` |
| Read multiple tokens | `readln().split(" ").map { it.toInt() }` |
| Read until EOF | `readlnOrNull() ?: break` |
| Legacy code you didn't write | `readLine()!!` (avoid) |

---

## 10. Rule of Thumb

> **Default to `readln()` in single-run programs.**
> Switch to `readlnOrNull()` when EOF should break a loop, exit cleanly, or be otherwise non-fatal.
> **Never** write `readLine()!!` — the `!!` is a lie you tell yourself.

---

## 11. Caveats & Gotchas

- **`readln()` throws `NoSuchElementException`**, not `EOFException`. The message is "EOF reached" — not always obvious.
- `print`/`println` are **buffered** by the JVM. For interactive prompts, call `System.out.flush()` after `print(...)` if the prompt doesn't appear.
- `readln()` includes the trailing newline in the result. (Correction: it does **not** include the newline.)
- `readln()` on an empty line returns `""`, not null.
- `readLine()` is `@DeprecatedWithImmutableString`... no, it's **not deprecated**, but it's legacy.
- `readLine()` returns null at EOF; `readln()` throws.

---

## 12. Best Practices

1. **Validate all parsed input** — `toIntOrNull()`, `toBoolean()`, etc.
2. **Trim when appropriate** — `readln().trim()` if trailing spaces matter.
3. **Don't mix `readLine()` and `readln()`** in the same file — pick one.
4. **Prefer `readlnOrNull()` in loops** — cleaner than `null`-checking manually.
5. **Use `toBigDecimalOrNull()`** for money — never `Double`.
6. **Name your prompts clearly** — "Enter your age (1-120): " beats "Input: ".

---

## 13. Complete Example

```kotlin
fun main() {
    println("=== Number Analyzer ===")

    while (true) {
        print("Enter a number (or 'q' to quit): ")

        val line = readlnOrNull() ?: break          // EOF → exit
        val input = line.trim()

        if (input.equals("q", ignoreCase = true)) break

        val number = input.toIntOrNull()
            ?: run {
                println("❌ Not a number. Try again.\n")
                continue
            }

        val isEven = number % 2 == 0
        val squared = number * number

        println("✔ $number is ${if (isEven) "even" else "odd"}, squared = $squared\n")
    }

    println("Bye!")
}
```
