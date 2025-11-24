package com.example.bt1_my_profile;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts; // Cần Import
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EditActivity extends AppCompatActivity {
    private EditText editTextName, editTextEmail;
    private ImageView profileImage;
    private UserProfile userProfile;
    private String currentImageUri; // Lưu URI ảnh mới nhất (ảnh cũ hoặc ảnh mới chọn)

    // Khai báo Launcher
    private ActivityResultLauncher<Intent> galleryLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit);

        this.userProfile = new UserProfile(this);

        // 1. LIÊN KẾT VIEWS (Khắc phục Lỗi 1)
        this.editTextName = findViewById(R.id.edit_profile_name);
        this.editTextEmail = findViewById(R.id.edit_profile_email);
        this.profileImage = findViewById(R.id.edit_profile_image); // 💡 ĐÃ KHẮC PHỤC LỖI CRASH

        // 2. TẢI THÔNG TIN VÀ ẢNH (Khắc phục Lỗi 2)
        this.editTextName.setText(this.userProfile.getName());
        this.editTextEmail.setText(this.userProfile.getEmail());

        currentImageUri = this.userProfile.getImageUri(); // Lấy URI ảnh cũ

        if (currentImageUri != null && !currentImageUri.isEmpty()) {
            this.profileImage.setImageURI(Uri.parse(currentImageUri));
        } else {
            this.profileImage.setImageResource(R.drawable.ic_launcher_foreground);
        }

        // 3. ĐĂNG KÝ LAUNCHER (Cho chức năng Chọn ảnh)
        registerGalleryLauncher();

        // 4. XỬ LÝ NÚT LƯU
        Button saveProfile = findViewById(R.id.btn_save_profile);
        saveProfile.setOnClickListener(e -> {
            editProfile();
            finish();
        });

        // 5. XỬ LÝ NÚT CHỌN ẢNH
        Button chooseImage = findViewById(R.id.btn_choose_image);
        chooseImage.setOnClickListener(e -> {
            openGallery();
        });

        // ... code EdgeToEdge ...
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void editProfile() {
        String newName = editTextName.getText().toString();
        String newEmail = editTextEmail.getText().toString();

        // LƯU dữ liệu mới (bao gồm cả URI ảnh mới nhất trong currentImageUri)
        this.userProfile.saveProfile(newName, newEmail, currentImageUri);
    }

    // Hàm mở Gallery
    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("image/*");
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        galleryLauncher.launch(intent);
    }

    // Hàm đăng ký kết quả từ Gallery
    private void registerGalleryLauncher() {
        galleryLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        Uri selectedImageUri = result.getData().getData();

                        if (selectedImageUri != null) {
                            getContentResolver().takePersistableUriPermission(
                                    selectedImageUri,
                                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                            );

                            // Cập nhật URI tạm thời và hiển thị ảnh
                            currentImageUri = selectedImageUri.toString();
                            profileImage.setImageURI(selectedImageUri);
                            Toast.makeText(this, "Ảnh đã được chọn!", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
        );
    }
}