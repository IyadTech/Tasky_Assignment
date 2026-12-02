package com.example.tasky_assignment;

import static android.view.View.INVISIBLE;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.tasky_assignment.databinding.ActivityAddUserBinding;

public class AddUserActivity extends AppCompatActivity {
    ActivityAddUserBinding binding;
    MyViewModel viewModel;

    Bitmap selectedBitmap;
    ActivityResultLauncher<Intent> launcher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult o) {
                    if (o.getResultCode() == RESULT_OK && o.getData() != null && o.getData().getData() != null) {
                        Uri uri = o.getData().getData();
                        try {
                            selectedBitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), uri);
                            binding.imageProfile.setImageBitmap(selectedBitmap);
                            binding.cameraIm.setVisibility(View.INVISIBLE);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityAddUserBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        binding.cameraIm.setVisibility(INVISIBLE);
        viewModel = new ViewModelProvider(this).get(MyViewModel.class);

        Intent intent = getIntent();

        if (intent != null) {
            String imageUriString = intent.getStringExtra("imagefromgallery");
            if (imageUriString != null) {
                Uri imageUri = Uri.parse(imageUriString);
                binding.imageProfile.setImageURI(imageUri);
            }


            Bitmap cameraBitmap = intent.getParcelableExtra("imageBitmap");
            if (cameraBitmap != null) {
                binding.imageProfile.setImageBitmap(cameraBitmap);
            }
        }
        binding.buttonIm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder aleirt = new AlertDialog.Builder(AddUserActivity.this);
                aleirt.setTitle("Choose a profile picture");
                aleirt.setMessage("choose one picture from the gallery?");
                aleirt.setNegativeButton("Gallery", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Intent intent = new Intent(Intent.ACTION_PICK);
                        intent.setType("image/*");
                        launcher.launch(intent);
                    }
                });
                aleirt.setNeutralButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                    }
                });
                aleirt.setCancelable(false);
                aleirt.show();
            }
        });
        binding.saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String fullName = binding.nameET.getText().toString();
                String address = binding.addressET.getText().toString();
                String email = binding.emailET.getText().toString();


                if (fullName.isEmpty()) {
                    binding.nameET.setError("please enter your name");
                    return;
                }
                if (email.isEmpty()) {
                    binding.emailET.setError("please enter your email");
                    return;
                } else if (!email.contains("@")) {
                    binding.emailET.setError("invalid email please enter email contains @");
                    return;
                }
                if (address.isEmpty()) {
                    binding.addressET.setError("please enter your address");
                    return;
                }
                User user = new User(fullName, email, address,selectedBitmap);
                viewModel.insertUser(user);
                Intent intent=new Intent(AddUserActivity.this,MainActivity.class);
                startActivity(intent);
            }
        });


    }
}
