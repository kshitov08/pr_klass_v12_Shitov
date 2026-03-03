fun main() {
    try {
        val tovars = Array(3){i -> Class()}
        for (i in 0..2){
            println("Введите данные товара ${i+1}")
            println("Введите название товара")
            tovars[i].name = readln().toString()
            while (tovars[i].name == "")
            {
                println("Нужно ввести название!!!")
                tovars[i].name = readln().toString()
            }
            println("Введите цену товара")
            tovars[i].price = readln().toDouble()
            while (tovars[i].price <= 0.0)
            {
                println("Цена товара не может быть меньше или равно 0")
                tovars[i].price = readln().toDouble()
            }
            println("Введите кол-во товара")
            tovars[i].kol = readln().toInt()
            while (tovars[i].kol < 0)
            {
                println("Кол-во товара не может быть меньше 0")
                tovars[i].kol = readln().toInt()
            }
        }
        println("---Информация о товарах---")
        for (i in 0..2)
        {
            tovars[i].ShowInfo()
            tovars[i].WhatCount()
            tovars[i].Expensive()
        }
    } catch (e: NumberFormatException){
        println("Ошибка, неверный формат числа")
    }
}