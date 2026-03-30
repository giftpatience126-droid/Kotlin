// operators

fun main(){

    // adding two numbers

    val num1=80
    val num2=20

    val addition:Int=num1+num2

    println("The sum is =$addition")

    // subtraction
   
    val subtraction:Int=num1-num2

    println("The difference is $subtraction")

    // division

    val division:Int=num1/num2

    println("The quotient is $division")

    // modulus
   

    val modulus:Int=num1%num2

    println("The modulus is $modulus")

    // multiplication

    val multiplication=num1*num2

    println("The product is $multiplication")

    // simple interest
    val principle=30000
    val rate=20
    val time=2

    val simpleinterest:Int=principle*rate/100*time

    println("The interest is $simpleinterest")

    // BMI
    val weight=70
    val height=1.75

    val bodymassindex=weight/(height*height)

    println("The body mass index is $bodymassindex")
}