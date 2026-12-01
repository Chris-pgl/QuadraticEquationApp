package com.example.myapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import com.example.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        /**
         * Data Binding
         * Questo crea il collegamento con il layout e ci restituisce un oggetto ActivityMainBinding.
         * A posto del setContentView(R.layout.activity_main)
         */
        val binding = DataBindingUtil.setContentView<ActivityMainBinding>(
            this,
            R.layout.activity_main
        )
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        /**
         * A posto di creare 3 oggetti A, B e C
         * Creo un oggetto equation di tipo MyEquation()
         * a cui passerò tutti i dati inseriti dall'utente tramite il binding
         * es:
         * equation.a = "4"
         * equation.b = "7"
         * equation.c = "9"
         * equation ha tutti i dati collegati tramite binding
         *
         * XML -> android:text="@{equation.a}, b} o c}" etc.
         */
        val equation = MyEquation()
        binding.equation = equation

        /**
         * lifecycleOwner,
         * che è utile quando il Data Binding deve osservare dati legati al ciclo di vita,
         * ad esempio LiveData.
         */
        binding.lifecycleOwner = this


    }
}