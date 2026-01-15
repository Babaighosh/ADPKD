package com.babai420.adpkd;


import android.app.ActionBar;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.EmailAuthProvider;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;

public class others_fragment extends Fragment {

    FirebaseAuth mAuth = FirebaseAuth.getInstance();

    @Override
    public View onCreateView(LayoutInflater inflater,ViewGroup container,Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_others_fragment, container, false);

        TextView log_out_menu = view.findViewById(R.id.log_out_menu);
        TextView edt_password_btn = view.findViewById(R.id.edt_password_btn);
        TextView del_accout_menu = view.findViewById(R.id.del_accout_menu);


        //set on click udpdate password
        edt_password_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                update_password();
            }
        });

        //set on click delete profile button
        del_accout_menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                delete_user();
            }
        });

        log_out_menu.setOnClickListener(v -> showLogoutDialog());

        return view;
    }

    void update_password() {
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(R.layout.update_password);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        EditText et_email_up_pass = dialog.findViewById(R.id.et_email_up_pass);
        EditText et_pass_up_pass = dialog.findViewById(R.id.et_pass_up_pass);
        EditText et_new_pass_up_pass = dialog.findViewById(R.id.et_new_pass_up_pass);
        Button btn_update_pass = dialog.findViewById(R.id.btn_update_pass);
        ImageView close_btn_up_pass = dialog.findViewById(R.id.close_btn_up_pass);

        close_btn_up_pass.setOnClickListener(v -> dialog.dismiss());

        btn_update_pass.setOnClickListener(v -> {
            if (et_email_up_pass.getText().toString().isEmpty()) {
                et_email_up_pass.setError("Please enter email id");
            } else if (et_pass_up_pass.getText().toString().isEmpty()) {
                et_pass_up_pass.setError("Please enter password");
            } else if (et_new_pass_up_pass.getText().toString().isEmpty()) {
                et_new_pass_up_pass.setError("Please enter new password");
            } else if (et_pass_up_pass.getText().toString().equals(et_new_pass_up_pass.getText().toString())) {
                Toast.makeText(requireActivity(), "New password cannot be the same as the existing password", Toast.LENGTH_SHORT).show();
            } else {
                // Create the AlertDialog
                AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
                builder.setTitle("Confirm Password Update")
                        .setMessage("Are you sure you want to update your password?")
                        .setPositiveButton("Yes", (dialogInterface, which) -> {
                            AuthCredential credential = EmailAuthProvider.getCredential(
                                    et_email_up_pass.getText().toString(),
                                    et_pass_up_pass.getText().toString()
                            );

                            mAuth.getCurrentUser().reauthenticate(credential).addOnCompleteListener(task -> {
                                if (task.isSuccessful()) {
                                    mAuth.getCurrentUser().updatePassword(et_new_pass_up_pass.getText().toString())
                                            .addOnCompleteListener(task1 -> {
                                                if (task1.isSuccessful()) {
                                                    Toast.makeText(requireActivity(), "Password updated", Toast.LENGTH_SHORT).show();
                                                    dialog.dismiss();
                                                } else {
                                                    Toast.makeText(requireActivity(), task1.getException().getMessage(), Toast.LENGTH_SHORT).show();
                                                }
                                            });
                                } else {
                                    Toast.makeText(requireActivity(), task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                                }
                            });
                        })
                        .setNegativeButton("Cancel", (dialogInterface, which) -> {
                            // Dismiss the confirmation dialog
                            dialogInterface.dismiss();
                        });

                AlertDialog alertDialog = builder.create();

                // Set the positive button color
                alertDialog.setOnShowListener(dialogInterface -> {
                    alertDialog.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(Color.RED);
                });

                alertDialog.show();
            }
        });

        dialog.show();
    }


    //dialog to show are you sure to log out account or not
    private void showLogoutDialog() {
        // Create an AlertDialog
        AlertDialog dialog = new AlertDialog.Builder(requireContext())
                .setTitle("Logout")
                .setMessage("Are you sure you want to log out?")
                .setPositiveButton("Yes", (dialogInterface, which) -> {
                    // Perform logout
                    FirebaseAuth.getInstance().signOut();

                    // Redirect to Login screen
                    Intent intent = new Intent(requireContext(), MainActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent);

                    requireActivity().finish(); // Close the current activity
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
                positiveButton.setTextColor(ContextCompat.getColor(requireContext(), R.color.red)); // Use your custom color here
            }
        });

        dialog.show(); // Show the dialog
    }


    public void delete_user() {
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(R.layout.delete_user);
        dialog.setCancelable(false); // Make the dialog non-cancelable unless closed explicitly
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.getWindow().setLayout(ActionBar.LayoutParams.MATCH_PARENT, 2000);

        EditText et_del_email = dialog.findViewById(R.id.et_del_email);
        EditText et_del_password = dialog.findViewById(R.id.et_del_password);

        Button btn_del_user = dialog.findViewById(R.id.btn_del_user);
        ImageView close_btn = dialog.findViewById(R.id.close_btn);

        close_btn.setOnClickListener(v -> dialog.dismiss());

        btn_del_user.setOnClickListener(v -> {
            if (et_del_email.getText().toString().isEmpty()) {
                et_del_email.setError("Please enter Email id");
            } else if (et_del_password.getText().toString().isEmpty()) {
                et_del_password.setError("Please enter Password");
            } else {
                // Show confirmation dialog before deleting the user
                AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
                builder.setTitle("Confirm Deletion");
                builder.setMessage("Are you sure you want to delete this account? This action cannot be undone.");

                // Set the positive button with red text
                builder.setPositiveButton("Delete", (dialogInterface, i) -> {
                    AuthCredential credential = EmailAuthProvider.getCredential(
                            et_del_email.getText().toString(),
                            et_del_password.getText().toString()
                    );

                    FirebaseAuth mAuth = FirebaseAuth.getInstance();
                    mAuth.getCurrentUser().reauthenticate(credential).addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            mAuth.getCurrentUser().delete().addOnCompleteListener(task1 -> {
                                if (task1.isSuccessful()) {
                                    Intent intent = new Intent(requireContext(), sign_up.class);
                                    startActivity(intent);
                                    requireActivity().finish();
                                } else {
                                    Toast.makeText(requireContext(), task1.getException().getMessage(), Toast.LENGTH_SHORT).show();
                                }
                            });
                        } else {
                            Toast.makeText(requireContext(), task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
                });

                // Set the negative button
                builder.setNegativeButton("Cancel", null);

                // Create the AlertDialog and set the positive button color
                AlertDialog alertDialog = builder.create();
                alertDialog.setOnShowListener(dialogInterface ->
                        alertDialog.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(Color.RED)
                );

                alertDialog.show();
            }
        });

        dialog.show();
    }


}
