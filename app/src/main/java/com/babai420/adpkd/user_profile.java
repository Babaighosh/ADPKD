package com.babai420.adpkd;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;


    public class user_profile extends AppCompatActivity {

        private FirebaseAuth firebaseAuth;
        private FirebaseUser currentUser;

    private TextView user_name, user_gmail,name_of_user;
    private FirebaseAuth mAuth;
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_profile);

        //for change the color of status bar
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(ContextCompat.getColor(this, R.color.blue));
        }

        user_name = findViewById(R.id.user_name);
        user_gmail = findViewById(R.id.user_gmail);
        name_of_user = findViewById(R.id.name_of_user);
        ImageButton back_btn_prf = findViewById(R.id.back_btn_prf);

        firebaseAuth = FirebaseAuth.getInstance();
        currentUser = firebaseAuth.getCurrentUser();

        mAuth = FirebaseAuth.getInstance();


        back_btn_prf.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(user_profile.this,home.class);
                startActivity(intent);
            }
        });



        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) {
            String userId = user.getUid();
            Log.d("ProfileActivity", "UserID: " + userId); // Debugging: Log the user ID
            databaseReference = FirebaseDatabase.getInstance().getReference("Users").child(userId);

            databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {

                    Log.d("ProfileActivity", "Snapshot: " + snapshot.getValue()); // Debugging: Log snapshot data
                    if (snapshot.exists()) {
                        // Deserialize user data
                        User2 currentUser = snapshot.getValue(User2.class);
                        if (currentUser != null) {
                            user_name.setText("" + currentUser.username);
                            user_gmail.setText("" + currentUser.email);
                            name_of_user.setText(currentUser.username);
                            name_of_user.setTextSize(16);
                        } else {
                            Toast.makeText(user_profile.this, "User data is null", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(user_profile.this, "User does not exist in database", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    Toast.makeText(user_profile.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        } else {
            Toast.makeText(user_profile.this, "No authenticated user found", Toast.LENGTH_SHORT).show();
        }


        Button logoutButton = findViewById(R.id.logoutButton);

        logoutButton.setOnClickListener(v -> showLogoutDialog());
    }


//for log out
        private void showLogoutDialog() {
            // Create an AlertDialog
            AlertDialog dialog = new AlertDialog.Builder(this)
                    .setTitle("Logout")
                    .setMessage("Are you sure you want to log out?")
                    .setPositiveButton("Yes", (dialogInterface, which) -> {
                        // Perform logout
                        FirebaseAuth.getInstance().signOut();

                        // Redirect to Login screen
                        Intent intent = new Intent(user_profile.this, MainActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
                        finish(); // Close the current activity
                    })
                    .setNegativeButton("No", (dialogInterface, which) -> {
                        // Dismiss the dialog
                        dialogInterface.dismiss();
                    })
                    .create(); // Create the dialog before showing it

            // Change the color of the positive button after the dialog is shown
            dialog.setOnShowListener(dialogInterface -> {
                Button positiveButton = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
                if (positiveButton != null) {
                    // Set the color of the positive button
                    positiveButton.setTextColor(ContextCompat.getColor(this, R.color.red)); // Use your custom color here
                }
            });

            dialog.show(); // Show the dialog
        }



    }


class User2 {
    public String username;
    public String email;

    public User2() {
        // Default constructor required for calls to DataSnapshot.getValue(User.class)
    }

    public User2(String username, String email) {
        this.username = username;
        this.email = email;
    }
}

