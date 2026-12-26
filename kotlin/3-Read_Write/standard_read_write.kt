fun main(){
    val age: Int;
    val roll: Int;

    // output: print(), println()
    // input: readln(), readlnOrNull(), readLine()

    print("Hello world")            // No new line break
    println("hello world")          // Output + New line

    // print("General text $variable")      // Using variable in single print
    println("hello " + " world")            // Using String concatenation
    println("hello " + 90)                  // Allowed

    // readln()                 // Best practice + never returns null + Null safe
    // readlnOrNull             // gracefull EOF handling + returns null + manual null handling
    // readLine()               // older, not suggested
    
    print("Enter your age: ")       
    age = readln().toInt();

    print("Enter your roll: ")
    roll = readln().toInt();

    // print(age, roll);
    println("Your age: $age\nYour roll: $roll")
    
}