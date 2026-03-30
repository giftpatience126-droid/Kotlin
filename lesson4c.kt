fun main(){
    // parameters-variables passed through in the function definition
    // arguments-actual values passed when calling the function
    greet("Gift")
    sayWelcome("Modcom")
}

fun greet(name:String){
    println("Hello $name")
}

fun sayWelcome(school:String){
    println("Welcome to $school")
}