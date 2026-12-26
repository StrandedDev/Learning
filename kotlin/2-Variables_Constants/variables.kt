fun main(){

    // Variables are created using 2 keywords: var, val
    
    var x: Int;     // Declaration (no value, name only)
    x = 50;         // Initialization (add value to name)
    println(x);
    
    var y: Int = 50;    // Definition (Strict typed)
    var z = 55;         // Defintion (Inferred)
    println(z);

    
    // var is mutable
    // val is immutable (runtime)

    val m: Int;    // Declared
    m = 70;        // Initialized (once) 
    m = 80;        // Cannot be reassigned once initialized
    println(m);

    val n: Int = 60;    // Defined, (Initialized once)
    n = 70;             // Cannot be reassigned after value has been initialized
    println(n);

    // val -> defined, no value assinged -> compiler does not know value of variable
    // val -> initialized, once -> compiler pushes the value in the variable, then locks it down
    // val -> reassignment, 2nd time -> variable is immutable now, throws error if tried to assign a new value
    
}