package com.babai420.adpkd;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class egfr extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_egfr);

        //change the color of system navigation bar
        getWindow().setNavigationBarColor(ContextCompat.getColor(this, R.color.black));

        //for change the color of status bar
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(ContextCompat.getColor(this, R.color.dark_blue));
        }

        Spinner spinner = findViewById(R.id.spinner);
        Spinner spinner2 = findViewById(R.id.spinner2);
        ImageView back_btn_egfr = findViewById(R.id.back_btn_egfr);


// Data for dropdown list
        final String[] items = {"Select an option","Male","Female"};
        final String[] items2 = {"Select an option","African-American","Non-African"};


        back_btn_egfr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(egfr.this, home.class);
                startActivity(intent);
            }
        });

// Adapter for Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, items) {
            @Override
            public boolean isEnabled(int position) {
                return position != 0; // Disable the first item (hint)
            }

            @Override
            public View getDropDownView(int position, View convertView, ViewGroup parent) {
                View view = super.getDropDownView(position, convertView, parent);
                TextView textView = (TextView) view;

                // Set color for hint and other items
                if (position == 0) {
                    textView.setTextColor(Color.BLUE); // Hint color
                } else {
                    textView.setTextColor(Color.BLACK); // Regular item color
                }
                return view;
            }
        };

        ArrayAdapter<String> adapter2 = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, items2) {
            @Override
            public boolean isEnabled(int position) {
                return position != 0; // Disable the first item (hint)
            }

            @Override
            public View getDropDownView(int position, View convertView, ViewGroup parent) {
                View view = super.getDropDownView(position, convertView, parent);
                TextView textView = (TextView) view;

                // Set color for hint and other items
                if (position == 0) {
                    textView.setTextColor(Color.BLUE); // Hint color
                } else {
                    textView.setTextColor(Color.BLACK); // Regular item color
                }

                return view;
            }
        };


        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        adapter2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner2.setAdapter(adapter2);

// Handle item selection
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) { // Exclude the hint
                    String selectedItem = parent.getItemAtPosition(position).toString();
                    Toast.makeText(egfr.this, "Selected: " + selectedItem, Toast.LENGTH_SHORT).show();
                }
            }


            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        });



        // Handle item selection
        spinner2.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) { // Exclude the hint
                    String selectedItem = parent.getItemAtPosition(position).toString();
                    Toast.makeText(egfr.this, "Selected: " + selectedItem, Toast.LENGTH_SHORT).show();
                }
            }


            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        });


        Button submit_btn = findViewById(R.id.submit_btn);
        EditText serum_creatinine = findViewById(R.id.serum_creatinine);
        EditText age = findViewById(R.id.age);


        submit_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try {
                            //getText from user and store in local variable

                    int edit_text1 = Integer.parseInt(age.getText().toString());
                    double edit_text2 = Double.parseDouble(serum_creatinine.getText().toString());
                    String edit_text3 = spinner.getSelectedItem().toString();
                    String edit_text4 = spinner2.getSelectedItem().toString();

                    double eGFR = calculateEGFR(edit_text1, edit_text2, edit_text3, edit_text4);

                    Intent intent = new Intent(egfr.this, egfrresult.class);        //intent to the eGFR result class
                    intent.putExtra("eGFRValue", eGFR);     //throw the eGFR value to result activiy
                    startActivity(intent);
                }catch (Exception e){
                    Toast.makeText(egfr.this, "Invalid input! Please check your value", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

                //calculation eGFR
    private double calculateEGFR(int edit_text1,double edit_text2,String edit_text3,String edit_text4) {
        double k = (edit_text3.equals("Female")) ? 0.7 : 0.9;
        double alpha = (edit_text3.equals("Female")) ? -0.329 : -0.411;
        double multiplier = (edit_text4.equals("African-American")) ? -1.209 : 1.0;


            double eGFR = 141 * Math.pow(Math.min(edit_text2 / k, 1), alpha)
                * Math.pow(Math.max(edit_text2 / k, 1), -1.209)
                * Math.pow(0.993, edit_text1) * multiplier;

        return eGFR;
    }
}