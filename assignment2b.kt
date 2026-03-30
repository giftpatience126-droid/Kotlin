fun main(){
    // using if statement, create a program to find if given year is leap or not
    val year=2022
    if(year%4==0){
        println("This is a leap year")
    }
    else{
        println("This is not a leap year")
    }

    val leap=2020
    when(leap%4){
        0->println("This is a leap year")
        else->println("This is not a leap year")
    }
}