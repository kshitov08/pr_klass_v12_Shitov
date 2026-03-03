class Class (
    var name: String = "",
    var price: Double = 0.0,
    var kol: Int = 0
        ){
    fun ShowInfo()
    {
        println("Товар: $name")
        println("Цена: $price")
        println("Количество: $kol")
    }
    fun WhatCount ()
    {
        when
        {
            (kol >= 100) -> println("Товаров много")
            (kol < 100 && kol >= 20) -> println("Товаров достаточно")
            (kol < 20 && kol > 0) -> println("Товаров мало")
            (kol == 0) -> println("Товаров нет")
        }
    }
    fun Expensive()
    {
        when
        {
            (price >= 1000) -> println("Товар дорогой")
            (price < 1000) -> println("Товар недорогой")
        }
    }
}
