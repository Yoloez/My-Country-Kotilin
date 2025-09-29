package com.example.mycountry

import android.app.AlertDialog
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.DatePicker
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mycountry.databinding.ActivityMainBinding
import java.sql.Date
import java.time.Month

class MainActivity : AppCompatActivity(),
    DatePickerDialog.OnDateSetListener,
        TimePickerDialog.OnTimeSetListener
    {

    private lateinit var binding: ActivityMainBinding

    private val countries = listOf<String>(
        "Indonesia",
        "Malaysia",
        "Singapura",
        "Vietnam",
        "Thailand",
        "Filipina",
        "Papua Nugini"
    )

    private lateinit var provinces: Array<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        provinces = resources.getStringArray(R.array.provinces)

        with(binding){
            val adapterCountry = ArrayAdapter(
                this@MainActivity, android.R.layout.simple_spinner_item,
                countries
            )
            //set adapter untuk dropdown
            adapterCountry.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerCountry.adapter = adapterCountry

            spinnerCountry.onItemSelectedListener = object: AdapterView.OnItemSelectedListener{
                override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                    val selectedCountry = countries[position]
                    Toast.makeText(this@MainActivity, selectedCountry, Toast.LENGTH_SHORT).show()
                }

                override fun onNothingSelected(p0: AdapterView<*>?) {
                    TODO("Not yet implemented")
                }
            }

            val adapterProvinces = ArrayAdapter(
                this@MainActivity, android.R.layout.simple_spinner_item, provinces
            )

            adapterProvinces.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerProvinces.adapter = adapterProvinces

            spinnerProvinces.onItemSelectedListener = object: AdapterView.OnItemSelectedListener{
                override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                    val selectedProvinces = provinces[position]
                    Toast.makeText(this@MainActivity, selectedProvinces, Toast.LENGTH_SHORT).show()
                }

                override fun onNothingSelected(p0: AdapterView<*>?) {
                    TODO("Not yet implemented")
                }
            }

            //1. buat adapter provinces
            //2. set adapter resource dropdown
            //3. assign  adapter ke UI
            //4. Handle on item selected

            //ambil tanggal yang dipilih user

            datePicker.init(
                datePicker.year,
                datePicker.month,
                datePicker.dayOfMonth
            ){_, year, month, day ->
                val selectedDate = "$day/${month + 1}/$year"
                Toast.makeText(this@MainActivity, selectedDate, Toast.LENGTH_SHORT).show()
            }
            timePicker.setOnTimeChangedListener { view, hourOfDay, minute ->
                val selectedTime = String.format("%02d:%02d", hourOfDay, minute)
                Toast.makeText(this@MainActivity, selectedTime, Toast.LENGTH_SHORT).show()
            }

            btnShowCalendar.setOnClickListener {
                val datePicker = DatePicker()
                datePicker.show(supportFragmentManager, "datePicker")
            }

            btnShowTimePicker.setOnClickListener {
                val timePicker = TimePicker()
                timePicker.show(supportFragmentManager, "timePicker")
            }

            btnShowAlertDialog.setOnClickListener {
                val builder = AlertDialog.Builder(this@MainActivity)
                builder.setTitle("Keluar")
                builder.setMessage("HALOO HANDOKO")
                builder.setPositiveButton("YAA") { dialog, which ->
                finish()
            }
                builder.setNegativeButton("NOOOO") { dialog, _ ->
                dialog.dismiss()
            }
// Membuat dan menampilkan dialog
                val dialog = builder.create()
                dialog.show()
            }
        }
    }

    override fun onDateSet(
        p0: android.widget.DatePicker?,
                           year: Int,
                           month: Int,
                           day: Int) {
        val selectedDate = "$day/${month + 1}/$year"
        Toast.makeText(this@MainActivity, selectedDate,
            Toast.LENGTH_SHORT).show()
    }
    override fun onTimeSet(
        p0: android.widget.TimePicker?,
                           hour: Int,
                           minute: Int) {
        val selectedTime = "$hour : $minute"
        Toast.makeText(this@MainActivity, selectedTime,
            Toast.LENGTH_SHORT).show()
    }


}