package com.example.myapplication

import androidx.databinding.BaseObservable
import androidx.databinding.Bindable
import com.example.myapplication.databinding.ActivityMainBinding
import kotlin.math.sqrt

class MyEquation: BaseObservable() {


    /**
     * @get:Bindable: rende la proprietà osservabile dal Data Binding.
     *
     * field: rappresenta il valore interno della proprietà a.
     *
     * notifyPropertyChanged(BR.a): comunica al Data Binding che a è cambiata.
     */
    @get:Bindable
    var a: String = ""
        set(value){
            if(field != value){
                field = value
                notifyPropertyChanged(BR.a)
            }
        }

    @get:Bindable
    var b: String =""
        set(value){
            if(field != value){
                field = value
                notifyPropertyChanged(BR.b)
            }
        }


    @get:Bindable
    var c: String = ""
        set(value){
            if(field != value){
                field = value
                notifyPropertyChanged(BR.c)
            }
        }






    fun solveEquation(): String {

        // Convertiamo le String in Double
        val a = a.toDoubleOrNull()
            ?: return "Invalid value for A"

        val b = b.toDoubleOrNull()
            ?: return "Invalid value for B"

        val c = c.toDoubleOrNull()
            ?: return "Invalid value for C"

        // Controlliamo che sia un'equazione di secondo grado
        if (a == 0.0) {
            return "A cannot be zero"
        }

        // Calcoliamo il discriminante
        val delta = b * b - 4 * a * c

        // Calcoliamo le soluzioni
        if (delta > 0) {

            val x1 = (-b + sqrt(delta)) / (2 * a)
            val x2 = (-b - sqrt(delta)) / (2 * a)

            return "X1 = $x1\nX2 = $x2"

        } else if (delta == 0.0) {

            val x = -b / (2 * a)

            return "X1 = X2 = $x"

        } else {

            return "No real solutions"
        }
    }

}