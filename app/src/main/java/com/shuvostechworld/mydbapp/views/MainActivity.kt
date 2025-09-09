package com.shuvostechworld.mydbapp.views

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.room.Room
import com.shuvostechworld.mydbapp.databinding.ActivityMainBinding
import com.shuvostechworld.mydbapp.db.User
import com.shuvostechworld.mydbapp.db.UserDatabase

class MainActivity : AppCompatActivity(), UserActions {
    private lateinit var binding: ActivityMainBinding
    private lateinit var db: UserDatabase
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        db = Room.databaseBuilder(applicationContext, UserDatabase::class.java, "user_db").allowMainThreadQueries().build()
        binding.addUserBtn.setOnClickListener {
            val intent = Intent(this, AddUserActivity::class.java)
            startActivity(intent)
        }

    }

    override fun onResume() {
        super.onResume()
        loadUsers()
    }
    private fun loadUsers() {
        val userList = db.getUserDao().getAllUsers()
        val userAdapter = UserAdapter(userList, this)
        binding.rvUsers.adapter = userAdapter
    }

    override fun onEditClicked(user: User) {
        val intent = Intent (this, AddUserActivity::class.java)
        intent.putExtra("USER_ID", user.id)
        intent.putExtra("USER_NAME", user.name)
        intent.putExtra("USER_AGE", user.age)
        intent.putExtra("USER_EMAIL", user.email)
        startActivity(intent)
    }

    override fun onDeleteClicked(user: User) {
        AlertDialog.Builder(this).setTitle("Delete User? ").setMessage("Are you sure you want to delete ${user.name}?").setPositiveButton("Yes") {_, _ ->
            db.getUserDao().deleteUser(user)
            loadUsers()
        }
            .setNegativeButton("No", null)
            .show()

    }


}

