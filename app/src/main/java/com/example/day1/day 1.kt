package com.example.day1
fun  main(){
    /*Create a Dictionary app using mapOf() function where user will type a word and your
    program should return the meaning of that word. */

    var word =mapOf(
        "Barbiecore" to "  fashion trend inspired by Barbie",
        "Athleisure" to "clothing designed for both athletic and casual wear",
        "Eco-anxiety  " to "chronic fear of environmental cataclysm",
        "Thirsty" to "having a strong desire for attention"
    )
    println("enter a word : ")
    val input : String =readln()
    println(" the meaning of $input is ${word[input]}")
//        println("all keys : ${word.keys}")
//        println("all values : ${word.values}")



    print("hello")
    println("hello world")
//    variable declaration
    var name  : String = "Yaseen" //mutable
    val age : Int = 16  //immutable
    //boolean
    val terms : Boolean = false //default value
    val weight : Double =0.0
    // string ko variable matra access garda dollar sign tara variable ko properties ni access garne vaye use ${name.uppercase()}
    println("My name is $name and age is $age")
    //array
    val age2 = arrayOf(10,20,30)
    age2[2] =50
    println(age2[2])
    //arraylist
    val numbers = ArrayList<Int>() //cannot directly initialize value as of arrayListOf
    val number = arrayListOf<Int>(10,20)


//for loop
    for(i in 0  until 10){
        print(i)
    }
    for(i in 0  .. 10){
        print(i)
    }


}
//function call
val result = calculate(a=5,b=3)




//function
fun calculate(a: Int, b: Int) : Int{
    return a+b
}
//
fun login(username:String, password:String): Unit {
}
