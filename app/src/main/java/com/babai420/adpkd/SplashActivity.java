package com.babai420.adpkd;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Window;
import android.view.WindowManager;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DELAY = 3000; // 3 seconds delay

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash); // Ensure this layout exists

        //change the color of system navigation bar
        getWindow().setNavigationBarColor(ContextCompat.getColor(this, R.color.black));

        //for change the color of status bar
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(ContextCompat.getColor(this, R.color.dark_blue));
        }


        // Add delay using Handler
        new Handler().postDelayed(() -> {
            FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();

            if (currentUser != null) {
                // Redirect to HomeActivity
                Intent intent = new Intent(SplashActivity.this, home.class);
                startActivity(intent);
            } else {
                // Redirect to SignUpActivity
                Intent intent = new Intent(SplashActivity.this, sign_up.class);
                startActivity(intent);
            }

            // Finish SplashActivity to remove it from the back stack
            finish();
        }, SPLASH_DELAY);
    }
}


