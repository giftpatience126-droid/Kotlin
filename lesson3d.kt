fun main(){
    var planets=arrayOf("Mercury","Venus","Earth","Mars","Jupiter","Saturn","Uranus","Neptune")
    for (i in planets){
        println(i)
    }

    var cars=arrayOf("Merecedes","Urus","Lamborghini","Ferarri","Range Rover","Volkswagen","G-wagon")
    println(cars.joinToString())
    for(car in cars){
        println(car)
    }

    var number=arrayOf(10,20,30,40)
    number[0]=50
    println(number.joinToString())
}