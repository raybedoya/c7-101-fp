package com.example.c7101a4

import androidx.appcompat.widget.DialogTitle

class Student(
    val name: String,
    val age: Int,
    val isActive: Boolean
)

class Book(
    val title: String,
    val author: String,
    val year: Int
)

class User(
    val username: String,
    val verified: Boolean
)   {
    fun showProfile() {
        println("username: $username")
        println("Verified: $verified")
    }
}

//Challenge 1

//function to calculate discount
fun main() {
    val originalPrice = 50.0
    val discountPercentage = 10.0

    val finalPrice = calculateDiscount(originalPrice, discountPercentage)

    println("Orignial price: $originalPrice")
    println("Discount: $discountPercentage%")
    println("Final price: $finalPrice")

    ///lamba example///////////lamba function///////////lamba function//////////////////////////
    val sayHi = {println("Hi!") }
    sayHi()

    val greet = { name: String -> println("Hello, $name")}
    greet("Ray")

    ////lambda that returns a value int///
    val multiply = {a: Int, b: Int -> a*b}
    println(multiply(6,10))


    /////challenge 2
    val sayWelcome = {println("Welcome") }
    sayWelcome()

    val add = {a: Int, b: Int -> a+b}
    println(add(8,8))

    val city = { name: String -> println("City, $name")}
    city("DC")
    //////////////////////////////////////////////////////////////////////////////////////////


    //challenge 3//////////////////

    val isEven = { number: Int -> number % 2 == 0 }

    val number1 = isEven(5)
    val number2 = isEven(6)
    println("Is 5 even? $number1")
    println("Is 6 even? $number2")

    val student1 = Student(name = "Ray", age = 39, isActive =true)
    println(student1.name)
    println(student1.age)
    println(student1.isActive)

    //another object user
    val user1 = User( username = "rbedoya", verified = true)
    user1.showProfile()

    val book1 = Book( title = "CLean Code", author =  "Robert Martin", 2008)

    var middleName: String? = null
    println(middleName)

    var nickname1: String? = "Rayb"
    print(nickname1?.length)

    //elvis operatior

    val displayName = nickname1 ?: "No nickname"
    println(nickname1?.length)
    println(displayName)

    //////challenge 5//////

    val moniker1: String? = null
    val gpa: Double? = null

    println("moniker: ${moniker1 ?: "Not provided"}")
    println("GPA: ${gpa ?: "None available"}")




}
fun calculateDiscount(price: Double, discount: Double): Double {
    val discountAmount = price * (discount / 100)
    val finalPrice = price - discountAmount

    return finalPrice
}