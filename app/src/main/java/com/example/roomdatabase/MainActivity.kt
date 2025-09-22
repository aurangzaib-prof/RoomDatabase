package com.example.roomdatabase

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import com.example.roomdatabase.databinding.ActivityMainBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        val db = Room.databaseBuilder(this, AppDatabase::class.java, "my_database").build()
        val userDAO = db.userDAO()

        binding.insertDataBTN.setOnClickListener {
            val firstName = binding.firstNameET.text.toString()
            val secondName = binding.secondNameET.text.toString()
            lifecycleScope.launch(Dispatchers.IO) {
                userDAO.insertAll(User(0, firstName, secondName))
            }
        }



        binding.deletebyIdBTN.setOnClickListener {
            val data = binding.delDataByIdEditText.text.toString().toInt()
            lifecycleScope.launch(Dispatchers.IO) {
                userDAO.deleteByID(data)
            }
        }


        binding.getAllDataBTN.setOnClickListener {
            lifecycleScope.launch {
                userDAO.getAll().collect {
                    binding.textView.text = it.toString()
                }
            }
        }

        binding.updateNote.setOnClickListener {
            lifecycleScope.launch(Dispatchers.IO) {
                userDAO.updateNote(User(42, "this is zaib updated", "this is zaib updated"))
            }
        }

    }
}