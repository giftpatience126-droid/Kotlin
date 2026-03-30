fun main(){
    val squarearea=Square()
    squarearea.areaofasquare()
    squarearea.perimeterofasquare()
}

class Square{

    val length=5
   

    fun areaofasquare(){
        val area=length*length
        println("The area of the square is $area")
    }

    fun perimeterofasquare(){
        val perimeter=length*4
        println("The perimeter is $perimeter")
    }
}