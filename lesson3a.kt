fun main(){
    // for loop- executes a block of code a given number of times

    for (number in 1..10){
        println(number)
    }

    println("....................")

    for(counter in 20..30){
        println("The counter is $counter")
    }

     println("....................")

    // for loop with step
    for(number in 1..10 step 2){
        println(number)
    }

     println("....................")

    for(number in 50..100 step 5){
        println(number)
    }

     println("....................")

    //  printing numbers coming down
    for(i in 10 downTo 1){
        println(i)
    }
}