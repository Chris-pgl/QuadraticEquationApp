package com.example.myapplication

import androidx.databinding.BaseObservable
import androidx.databinding.Bindable
import com.example.myapplication.databinding.ActivityMainBinding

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







}