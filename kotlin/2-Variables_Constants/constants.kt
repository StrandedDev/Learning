const val x: Int = 60;


fun main() {

    // Constants
    // 
    // const val -> creates a compile-time immutable constant
    // const keyworst MUST be paired with a val keyword to work
    // const val -> MUST be declared and initialized together, also it must contain a value

    // val -> runtime constant
    // const val -> compile-time constant
    // const val -> Does not work in local scope, must be outside of the function

    /*
        It must belong to a type (a top-level file class, an object, or a companion object) so that other code can reference it as ClassName.CONSTANT and get it inlined.
    */

    
    println(x);


}
