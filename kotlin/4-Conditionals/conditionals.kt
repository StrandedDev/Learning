fun main(){

    val marks:Int = 90;

    if(marks < 40) println("Failed");
    else if(marks in 40..50) println("You got D");
    else if(marks in 50..70) println("You Can Do Better");
    else if(marks >= 90) println("OK you're the principal");    
    else if(marks >= 80 && marks <=90) println("A+ Hell Yeah!");
    else println("Your dog ate the report card ?");
    

    if(marks > 20) println("Meow");

    
}