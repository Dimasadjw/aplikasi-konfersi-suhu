package com.example.konfersisuhu3b

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val InputTemperatur: EditText = findViewById(R.id.editTextInputTemperatur)
        val HasilKonversi: TextView = findViewById(R.id.textViewHasilKonfersi)
        val btnC2F: Button = findViewById(R.id.btnCelcius2Farenhait)
        val btnC2R: Button = findViewById(R.id.btnCelcius2Reamur)
        val btnF2C: Button = findViewById(R.id.btnFarenheit2Celcius)
        val btnF2R: Button = findViewById(R.id.btnFarenheit2Reamur)
        val btnR2C: Button = findViewById(R.id.btnReamur2Celcius)
        val btnR2F: Button = findViewById(R.id.btnReamur2Farenheit)

        fun konversi(input: String, rumus: (Double) -> Double, satuan: String): String {
            val nilai = input.toDoubleOrNull() ?: 0.0
            return "${rumus(nilai)} $satuan"
        }

        btnC2F.setOnClickListener {
            HasilKonversi.text = konversi(InputTemperatur.text.toString(), { c -> (c * 9 / 5) + 32 }, "°F")
        }

        btnC2R.setOnClickListener {
            HasilKonversi.text = konversi(InputTemperatur.text.toString(), { c -> c * 4 / 5 }, "°R")
        }

        btnF2C.setOnClickListener {
            HasilKonversi.text = konversi(InputTemperatur.text.toString(), { f -> (f - 32) * 5 / 9 }, "°C")
        }

        btnF2R.setOnClickListener {
            HasilKonversi.text = konversi(InputTemperatur.text.toString(), { f -> (f - 32) * 4 / 9 }, "°R")
        }

        btnR2C.setOnClickListener {
            HasilKonversi.text = konversi(InputTemperatur.text.toString(), { r -> r * 5 / 4 }, "°C")
        }

        btnR2F.setOnClickListener {
            HasilKonversi.text = konversi(InputTemperatur.text.toString(), { r -> (r * 9 / 4) + 32 }, "°F")
        }


//        //        perhitungan celcius
//        fun KonversiC2F(input: String, konversi: (Double)-> String):String{
//            val c = input.toDoubleOrNull() ?: 0.0
//            val f = (c * 9/5) + 32
//            return konversi(f)
//        }
//        fun KonversiC2R(input: String, konversi: (Double)-> String):String{
//            val c = input.toDoubleOrNull() ?: 0.0
//            val r = c * 4/5
//            return konversi(r)
//        }
//
//        //        perhitungan fahrenheit
//        fun KonversiF2C(input: String, konversi: (Double)-> String):String{
//            val f = input.toDoubleOrNull() ?: 0.0
//            val c = (f - 32) * 5/9
//            return konversi(c)
//        }
//
//        fun KonversiF2R(input: String, konversi: (Double)-> String):String{
//            val f = input.toDoubleOrNull() ?: 0.0
//            val r = (f - 32) * 4/9
//            return konversi(r)
//        }
//
//        fun KonversiR2C(input: String, konversi: (Double)-> String):String{
//            val r = input.toDoubleOrNull() ?: 0.0
//            val c = r * 5/4
//            return konversi(c)
//        }
//        fun KonversiR2F(input: String, konversi: (Double)-> String):String{
//            val r = input.toDoubleOrNull() ?: 0.0
//            val f = (r * 9/4) + 32
//            return konversi(f)
//        }
//
////        ini proses pemanggilan fungsinya
//        btnC2F.setOnClickListener {
//            val input = InputTemperatur.text.toString()
//            val hasil = KonversiC2F(input, { ini_konversi -> "$ini_konversi °F"})
//            HasilKonversi.text = hasil
//        }
//
//        btnC2R.setOnClickListener {
//            val input = InputTemperatur.text.toString()
//            val hasil = KonversiC2R(input, { ini_konversi -> "$ini_konversi °R"})
//            HasilKonversi.text = hasil
//        }
//
//        btnF2C.setOnClickListener {
//            val input = InputTemperatur.text.toString()
//            val hasil = KonversiF2C(input, { ini_konversi -> "$ini_konversi °C"})
//            HasilKonversi.text = hasil
//        }
//
//        btnF2R.setOnClickListener {
//            val input = InputTemperatur.text.toString()
//            val hasil = KonversiF2R(input, {ini_konversi -> "$ini_konversi °R"})
//            HasilKonversi.text = hasil
//        }
//
//        btnR2C.setOnClickListener {
//            val input = InputTemperatur.text.toString()
//            val hasil = KonversiR2C(input, { ini_konversi -> "$ini_konversi °C"})
//            HasilKonversi.text = hasil
//        }
//
//        btnR2F.setOnClickListener {
//            val input = InputTemperatur.text.toString()
//            val hasil = KonversiR2F(input, { ini_konversi -> "$ini_konversi °F"})
//            HasilKonversi.text = hasil
//        }

            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
    }
}