# Kotlin `var` / `val` / `const val` — Cheatsheet

## One-Liner Definitions

| Keyword | What it means |
|---|---|
| `var` | Mutable reference — reassignable |
| `val` | Immutable reference — assigned once at runtime |
| `const val` | Compile-time constant — inlined into bytecode |

## Full Comparison Table

| | `var` | `val` | `const val` |
|---|---|---|---|
| Reassignable? | ✅ | ❌ | ❌ |
| Value known when? | Runtime | Runtime | **Compile time** |
| Scope | Anywhere | Anywhere | Top-level, `object`, `companion object` only |
| Types allowed | Any | Any | Primitives + `String` only |
| Bytecode | Field + getter + setter | Final field + getter | **Inlined literal** (no field) |
| Usable in annotations? | ❌ | ❌ | ✅ |
| Custom getter? | ✅ | ✅ | ❌ |
| Java equivalent | `int x` | `final int x` | `static final int x` |
| Must init at declaration? | No (local) | No (local) | **Yes** |

## Rules of Thumb

- **Default to `val`** — only reach for `var` when the value genuinely changes.
- **If you can write the value on a whiteboard before running the program → `const val`**.
- **If it needs the app running to compute → `val`**.
- **If it changes over the object's lifetime → `var`**.

## Tricks & Shortcuts

| Trick | Why |
|---|---|
| `const val` inlines the literal — no field, no getter | Zero runtime cost for the reference |
| Local `val` doesn't need `const` — the compiler already constant-folds within the function | `const` only adds value across compilation boundaries |
| `const val` can't be local — there's no external code to inline into | By design |
| `const` is a soft keyword — only valid with `val` | `const x = 5` is a compile error |
| `const val` must be initialized on the same line | No deferred assignment possible |
| Changing a `const val` in a library requires recompiling consumers | Because it's inlined, not looked up |

## Caveats & Gotchas

1. **`const val` is NOT just "a faster `val`"** — it's a different mechanism (compile-time inlining vs. runtime field).
2. **`val` immutability ≠ object immutability** — `val list = mutableListOf(1)` is a read-only *reference* to a mutable object.
3. **`const val` in annotations** — this is the one place where `val` simply can't substitute.
4. **Binary compatibility trap** — if you change `const val` in a published library, all consumers must recompile. For public APIs, prefer `val` (a `final` field) to avoid this.
5. **`val` never throws at runtime for reassignment** — the compiler catches it. Only the *initializer expression* can throw.
6. **Naming convention** — `UPPER_SNAKE_CASE` for `const val`, `camelCase` for `val`/`var`.

## Best Practices

| Practice | Reason |
|---|---|
| Prefer `val` over `var` everywhere | Reduces accidental mutation, thread-safety wins |
| Use `const val` for true literals (limits, version strings, config keys) | Zero runtime cost, usable in annotations |
| Group related `const val`s in an `object` | Namespacing without a class instance |
| Avoid `const val` in public library APIs | Binary compatibility risk |
| Use `val` for computed values, object references, collection initializers | `const` can't handle these |
| Use `var` sparingly and with a clear reason | Each `var` is a potential concurrency bug |

## Memory Aid

```
const val  →  "I can write this on a whiteboard"     (compile time)
val        →  "I can write this after the app starts" (runtime, once)
var        →  "This changes as the program runs"     (runtime, many times)
```



| | `var` | `val` | `const val` |
|---|---|---|---|
| **Mutable?** | Yes — can reassign | No — assigned once | No — assigned once |
| **When is value known?** | Any time (runtime) | Once, at runtime | At **compile time** |
| **Where can you declare it?** | Anywhere (local, property, param) | Anywhere | Top-level, `object`, or `companion object` only |
| **Allowed types** | Any | Any | Primitives + `String` only |
| **Bytecode** | Field + getter + setter | Final field + getter | Value **inlined** into every usage site |
| **Can use in annotations?** | No | No | Yes |
| **Custom getter allowed?** | Yes | Yes | No |
| **Java equivalent** | `int x` | `final int x` | `static final int x` (inlined) |
