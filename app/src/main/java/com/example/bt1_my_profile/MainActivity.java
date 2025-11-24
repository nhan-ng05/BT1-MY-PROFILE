package com.example.bt1_my_profile;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private TextView textName,textEmail;
    private ImageView profileImage;
    private UserProfile userProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // lưu data
        this.userProfile = new UserProfile(this);

        // lấy các content text + image
        this.textName = findViewById(R.id.profile_name);
        this.textEmail = findViewById(R.id.profile_email);
        this.profileImage = findViewById(R.id.profile_image);

        // lấy nút edit
        Button editButton = findViewById(R.id.btn_edit);
        editButton.setOnClickListener(e -> {
            Intent intent = new Intent(MainActivity.this, EditActivity.class);

            // khởi động activity mới
            startActivity(intent);
        });

        loadUserProfile();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void loadUserProfile() {
        String name = this.userProfile.getName();
        String email = this.userProfile.getEmail();
        String imageUriString = this.userProfile.getImageUri();

        this.textName.setText(name);
        this.textEmail.setText(email);

        if (imageUriString != null && !imageUriString.isEmpty()) {
            try {
                Uri imageUri = Uri.parse(imageUriString);
                this.profileImage.setImageURI(imageUri);
            } catch (Exception e) {
                this.profileImage.setImageResource(R.drawable.ic_launcher_background);
            }
        } else {
            this.profileImage.setImageResource(R.drawable.ic_launcher_background);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        // Tải lại dữ liệu mỗi khi Activity hiện ra
        loadUserProfile();
    }
}