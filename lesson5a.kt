fun main(){
    // OOP-Object Oriented Programming
    // This is a way of writing code by organising it into classes(a blueprint eg car) and objects(an actual instance of the class eg Maybach)

    val myobject=Person()
    myobject.eat()
    myobject.speak()
    myobject.yawn()
}
class Person{

    // state of class person
    
    var name="Joe"
    var age=20

    // methods/functions to class person

    fun speak(){
        println("The person $name can speak")
    }

    fun eat(){
        println("The person $name can eat and is $age years old")
    }

    fun yawn(){
        println("The person $name is yawning")
    }




}