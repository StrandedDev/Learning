
// Primitives

// Numerical 

val a: Int = 123;
val b: Double = 123.456;
val c: Float = 123.456f;                // f is required for float literals
val d: Long = 1234567890123456789L;     // L is required for long literals

val e: Byte = 123;                      // byte size is 1 byte
val f: Short = 12345;                   // byte size is 2 bytes
val g: UByte = 123u;                    // unsigned byte size is 1 byte
val h: UShort = 12345u;                 // unsigned short size is 2 bytes
val i: UInt = 1234567890u;              // unsigned int size is 4 bytes
val j: ULong = 1234567890123456789u;    // unsigned long size is 8 bytes

val k: Int = 0b00001010;                // binary literal
val l: Int = 0x0A;                      // hexadecimal literal
val m: Int = 0o12;                      // octal literal

val n: Int = 123_456;                   // underscores can be used for readability

val o: Double = 1.23e4;                  // scientific notation
val p: Double = 1.23e-4;                 // scientific notation with negative exponent
val q: Double = 1.23E4;                  // scientific notation with uppercase E
val r: Double = 1.23E-4;                 // scientific notation with uppercase E and negative exponent


// Character

val s: Char = 'A';                      // single character, single quotes


// Boolean

val t: Boolean = true;                  // boolean value true


// String

val u: String = "Hello, World!";       // string literal, double quotes


// Nullable types

// The '?' operator is used to denote a nullable type
// The '!!' operator is used to assert that a nullable type is not null

val nullableInt: Int? = null;                    // nullable integer
val nullableString: String? = null;              // nullable string
val length: Int = nullableString!!.length;       // assert that nullableString is not null 


// Non-primitive types 

// Arrays

val v: IntArray = intArrayOf(1, 2, 3, 4, 5);            // array of integers
val w: DoubleArray = doubleArrayOf(1.0, 2.0, 3.0);      // array of doubles
val x:CharArray = charArrayOf('a', 'b', 'c');           // array of characters
val y: BooleanArray = booleanArrayOf(true, false);      // array of booleans
val z: StringArray = arrayOf("Hello", "World");         // array of strings

// Collections

val list: List<Int> = listOf(1, 2, 3, 4, 5);                        // immutable list of integers
val mutableList: MutableList<Int> = mutableListOf(1, 2, 3, 4, 5);   // mutable list of integers

val set: Set<Int> = setOf(1, 2, 3, 4, 5);                           // immutable set of integers
val mutableSet: MutableSet<Int> = mutableSetOf(1, 2, 3, 4, 5);      // mutable set of integers

val map: Map<String, Int> = mapOf("one" to 1, "two" to 2, "three" to 3);                        // immutable map of string to integer
val mutableMap: MutableMap<String, Int> = mutableMapOf("one" to 1, "two" to 2, "three" to 3);   // mutable map of string to integer


// Type inference (type is automatically inferred by the compiler)

val inferredInt = 123;                          // type is inferred as Int
val inferredString = "Hello, World!";           // type is inferred as String
val inferredDouble = 123.456;                   // type is inferred as Double


// Type casting (type conversion is done explicitly)

val intToDouble: Double = a.toDouble();        // convert Int to Double
val doubleToInt: Int = b.toInt();              // convert Double to Int 


// Type checking (check if a variable is of a certain type)
// The 'is' operator is used for type checking

// if (a is Int) {
//     println("$a is an Int");
// } else {
//     println("$a is not an Int");
// }


// Type alias (create a new name for an existing type)
// The 'typealias' keyword is used for type aliasing

typealias Age = Int;                          // create a new name 'Age' for the type 'Int'


// Type parameters (generic types) (create a class or function that can work with different types)
// The 'T' is a type parameter that can be replaced with any type


