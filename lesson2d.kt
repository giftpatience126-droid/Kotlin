fun main(){
    val marks=0
    if(marks>0 && marks<30){
        println("Below average")
    }
    else if(marks>30 && marks<=51){
        println("Average")
    }
    else if(marks>51 && marks<=71){
        println("Above average")
    }
    else if(marks>71 && marks<=100){
        println("You passed")
    }
    else{
        println("Invalid marks")
    }

}