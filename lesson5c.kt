fun main(){

   val dogObject=Dog()

   dogObject.eat()
   dogObject.bark()

}

 //inheritance is where the child class inherits from the parent class


open class Animal{

    fun eat(){
        println("The animal can eat")
    }
}



class Dog:Animal(){

    fun bark(){
        println("The animal dog can bark")
    }
}