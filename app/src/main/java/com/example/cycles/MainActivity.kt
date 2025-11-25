package com.example.cycles

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val arrayFruits = listOf("apple", "orange", "mulberries")
        Log.d("MyLog", "${arrayFruits.indices}") // indices показывает диапазон массива

        for(index in 0..2) Log.d("MyLog", "Index: $index -> ${arrayFruits[index]}")

        val d = 0..2 // диапазон можно занести в переменную
        for(index in d) Log.d("MyLog", "Index: $index -> ${arrayFruits[index]}")

        for(index in arrayFruits) Log.d("MyLog", index)

        for(index in arrayFruits.indices) Log.d("MyLog","$index" ) // теперь мы печатаем
        // не эелементы массива, а их индексы

        for((index, item) in arrayFruits.withIndex()) Log.d("MyLog", "$index, $item")
        // чтобы получить от массива и индекс и элемент

        for(index in 10 downTo 4)  Log.d("MyLog", "Index: $index ")
        // чтобы считать в обратном порядке

        for(index in 10 downTo 4 step 2)  Log.d("MyLog", "Index: $index ")
        // чтобы считать с определенным шагом

        for (index in 1 until arrayFruits.size) Log.d("MyLog", "Index: $index ")
        // чтобы перебирать не с нулевого, а с первого(или другого) элемента массива до последнего

        arrayFruits.forEach{
            Log.d("MyLog", " $it ") // перебирает все элементы массива
        }

        var i = 0
        while (i < 10) {
            Log.d("MyLog", " $i ")
            i++
        }

        var fruit = ""
        var counter = 0
        while (fruit != "orange") {
            fruit = arrayFruits[counter]
            Log.d("MyLog", " $fruit ")
            counter++
        }

        do {
            Log.d("MyLog", " launched ")
        } while (false)
    }
}