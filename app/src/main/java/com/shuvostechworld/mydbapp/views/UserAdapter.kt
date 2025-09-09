package com.shuvostechworld.mydbapp.views

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.shuvostechworld.mydbapp.databinding.CardViewBinding
import com.shuvostechworld.mydbapp.db.User

interface UserActions {
    fun onEditClicked(user: User)
    fun onDeleteClicked(user: User)
}

class UserAdapter (private val userList: List<User>, private val actions: UserActions) : RecyclerView.Adapter<UserAdapter.UserViewHolder>(){
    class UserViewHolder(val binding: CardViewBinding, private val actions: UserActions) : RecyclerView.ViewHolder(binding.root) {
        fun bind(user: User) {
            binding.tvName.text = user.name
            binding.tvAge.text = user.age.toString()
            binding.tvEmail.text = user.email
            binding.btnUpdate.setOnClickListener {
                actions.onEditClicked(user)
            }
            binding.btnDelete.setOnClickListener {
                actions.onDeleteClicked(user)
            }

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = CardViewBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding, actions)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val currentUser = userList[position]
        return holder.bind(currentUser)
    }

    override fun getItemCount(): Int {
        return userList.size
    }
}

