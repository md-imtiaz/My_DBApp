package com.shuvostechworld.mydbapp.views

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.room.Room
import com.shuvostechworld.mydbapp.R
import com.shuvostechworld.mydbapp.databinding.ActivityAddUserBinding
import com.shuvostechworld.mydbapp.databinding.ActivityMainBinding
import com.shuvostechworld.mydbapp.db.User
import com.shuvostechworld.mydbapp.db.UserDatabase

class AddUserActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddUserBinding
    private lateinit var db: UserDatabase
    private var userId: Int = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddUserBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type   .systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        db = Room.databaseBuilder(
            applicationContext,
            UserDatabase::class.java,
            "user_db"
        ).allowMainThreadQueries().build()
        userId = intent.getIntExtra("USER_ID", 0)
        if (userId != 0) {
            binding.etUserName.setText(intent.getStringExtra("USER_NAME"))
            binding.etUserAge.setText(intent.getIntExtra("USER_ID", 0).toString())
            binding.etUserEmail.setText(intent.getStringExtra("USER_EMAIL"))
            binding.btnAddUser.text = "Update user"
        }
        binding.btnAddUser.setOnClickListener {
            val name = binding.etUserName.text.toString().trim()
            val age = binding.etUserAge.text.toString().trim().toInt()
            val email = binding.etUserEmail.text.toString().trim()
            saveOrUpdateUser(name, age, email)
        }

    }
    private fun saveOrUpdateUser(name: String, age: Int, email: String) {
        if (userId != 0) {
            val user = User(id = userId, name= name, age = age, email = email)
            db.getUserDao().updateUser(user)
        }
        else {
            val user = User(name = name, age =  age, email = email)
            db.getUserDao().addUser(user)
            }
        finish()
        }



}

