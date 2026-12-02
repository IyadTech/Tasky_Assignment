package com.example.tasky_assignment;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tasky_assignment.databinding.ActivityMainBinding;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements usersLiseniter {
    ActivityMainBinding binding;
    UserAdapter adapter;
    ArrayList<User> userList = new ArrayList<>();
    MyViewModel viewModel;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        viewModel = new ViewModelProvider(this).get(MyViewModel.class);
        adapter = new UserAdapter(userList, this);

        binding.recyclerview.setAdapter(adapter);
        RecyclerView.LayoutManager lm = new LinearLayoutManager(MainActivity.this,
                LinearLayoutManager.VERTICAL, false);
        binding.recyclerview.setLayoutManager(lm);

        viewModel.getAllUser().observe(this,users -> {
            userList.clear();
            userList.addAll(users);
            adapter.notifyDataSetChanged();
        });
        binding.adduserIm.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddUserActivity.class);
            startActivity(intent);
        });
    }

    @Override
    public void onDelete(User user) {
        viewModel.deleteUser(user);
    }
}