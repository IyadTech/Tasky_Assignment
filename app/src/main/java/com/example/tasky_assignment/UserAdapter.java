package com.example.tasky_assignment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tasky_assignment.databinding.UsersDetailsItemBinding;

import java.util.ArrayList;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.users_vh> {

    ArrayList<User> users;
    UsersDetailsItemBinding binding;
    usersLiseniter usersLiseniter;

    public UserAdapter(ArrayList<User> users, usersLiseniter usersLiseniter) {
        this.users = users;
        this.usersLiseniter = usersLiseniter;
    }

    @NonNull
    @Override
    public UserAdapter.users_vh onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        UsersDetailsItemBinding binding = UsersDetailsItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);

        users_vh devices_vh = new users_vh(binding);
        return devices_vh;
    }

    @Override
    public void onBindViewHolder(@NonNull UserAdapter.users_vh holder, int position) {
        User user = users.get(position);
        holder.fullName.setText(user.getFullName());
        holder.email.setText(user.getEmail());
        holder.address.setText(user.getAddress());
        if (user.getPhoto() != null) {
            holder.profileIm.setImageBitmap(user.getPhoto());
        } else {
            holder.profileIm.setImageResource(R.drawable.ic_launcher_foreground);
        }

        holder.deleteIm.setOnClickListener(v -> {
            int position1=holder.getBindingAdapterPosition();
            User selecteduser=users.get(position1);
                usersLiseniter.onDelete(selecteduser);
        });
    }

    @Override
    public int getItemCount() {
        return users.size();
    }

    public static class users_vh extends RecyclerView.ViewHolder {


        TextView fullName;
        TextView email;
        TextView address;

        ImageView deleteIm;
        ImageView profileIm;

        public users_vh(@NonNull UsersDetailsItemBinding binding) {
            super(binding.getRoot());

            fullName = binding.userNameTx;
            email = binding.emailTx;
            address = binding.addressTx;
            deleteIm = binding.deleteIm;
            profileIm = binding.profileIm;
        }
    }
}
