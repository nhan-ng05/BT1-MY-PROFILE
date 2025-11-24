package com.example.bt1_my_profile;

import android.content.Context;
import android.content.SharedPreferences;

public class UserProfile {
    private static final String PREF_NAME = "UserProfile";
    private static final String KEY_NAME = "name";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_IMAGE_URI = "image_uri";
    private final SharedPreferences sharedPreferences;

    public UserProfile(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME,Context.MODE_PRIVATE);
    }

    public void saveProfile(String name,String email,String imageUri) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_NAME,name);
        editor.putString(KEY_EMAIL,email);
        editor.putString(KEY_IMAGE_URI,imageUri);
        editor.apply();
    }

    public String getName() {
        return sharedPreferences.getString(KEY_NAME, "Nguyễn Văn A"); // Giá trị mặc định
    }

    public String getEmail() {
        return sharedPreferences.getString(KEY_EMAIL, "a@example.com"); // Giá trị mặc định
    }

    public String getImageUri() {
        return sharedPreferences.getString(KEY_IMAGE_URI, null);
    }
}
