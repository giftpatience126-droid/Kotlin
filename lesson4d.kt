fun main(){
    addition(80,20)
    subtraction(80,20)
    multiplication(80,20)
    division(80,20)
    modulus(80,20)
}

fun addition(num1:Int,num2:Int){
    val add=num1+num2
    println("The sum is $add")
    println("............")
}

fun subtraction(num1:Int,num2:Int){
    val subtract=num1-num2
    println("The difference is $subtract")
    println("............")
}

fun multiplication(num1:Int,num2:Int){
    val multiplication=num1*num2
    println("The product is $multiplication")
    println("............")
}

fun division(num1..
:Int,num2:Int){
    val division=num1/num2
    println("The quotient is $division")
    println("............")
}

fun modulus(num1:Int,num2:Int){
    val modulus=num1%num2
    println("the modulus is $modulus")

}
