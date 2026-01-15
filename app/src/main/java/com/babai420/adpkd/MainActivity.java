package com.babai420.adpkd;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.InputType;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.babai420.adpkd.home;
import com.babai420.adpkd.sign_up;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity {



    private Button signin_btn;
    private EditText signin_email,signin_password;
    private FirebaseAuth mAuth;
    private TextView redirectsignup;
    private TextView forgotPassword;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        //change the color of system navigation bar
        getWindow().setNavigationBarColor(ContextCompat.getColor(this, R.color.black));

        //for change the color of status bar
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(ContextCompat.getColor(this, R.color.dark_blue));
        }


        forgotPassword = findViewById(R.id.forgotPassword);
        signin_btn = findViewById(R.id.signin_btn);
        signin_email = findViewById(R.id.signin_email);
        signin_password = findViewById(R.id.signin_password);
        redirectsignup = findViewById(R.id.redirectsignup);
        mAuth = FirebaseAuth.getInstance();


        forgotPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (signin_email.getText().toString().isEmpty()) {
                    signin_email.setError("Please enter email id");
                } else {
                    mAuth.sendPasswordResetEmail(signin_email.getText().toString()).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            Toast.makeText(MainActivity.this, "Password reset link sent", Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }
        });

        //under line for sign in button
        String signup = "<u>Sign up</u>";
        redirectsignup.setText(Html.fromHtml(signup,Html.FROM_HTML_MODE_LEGACY));

        //find eye icon id
        ImageView ivTogglePassword = findViewById(R.id.ivTogglePassword);

        final boolean[] isPasswordVisible = {false};

        //set the color of icon

        //onclick on eye icon to exicuting show/hide password
        ivTogglePassword.setOnClickListener(v -> {
            if (isPasswordVisible[0]) {
                signin_password.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                ivTogglePassword.setImageResource(R.drawable.hidden);
            } else {
                signin_password.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                ivTogglePassword.setImageResource(R.drawable.eye);
            }
            isPasswordVisible[0] = !isPasswordVisible[0];
            signin_password.setSelection(signin_password.getText().length());
        });

        signin_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = signin_email.getText().toString().trim();
                String password = signin_password.getText().toString().trim();

                if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {
                    Toast.makeText(MainActivity.this, "All fields are required!", Toast.LENGTH_SHORT).show();
                    return;
                }

                mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(MainActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(MainActivity.this, home.class));
                        finish();
                    } else {
                        Toast.makeText(MainActivity.this, "Login Failed: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });


        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean("isAuthenticated", true); // Set to false when the user logs out
        editor.apply();


        redirectsignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, sign_up.class);
                try {
                    startActivity(intent);
                }catch (Exception e){

                }
            }
        });

    }
}