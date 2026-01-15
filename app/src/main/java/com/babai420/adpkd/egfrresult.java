package com.babai420.adpkd;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class egfrresult extends AppCompatActivity {

    TextView result;
    ImageView view;
    SeekBar priceSeekBar;
    TextView sliderValue;
    TextView about_stage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_egfrresult);

        //change the color of system navigation bar
        getWindow().setNavigationBarColor(ContextCompat.getColor(this, R.color.black));

        //for change the color of status bar
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(ContextCompat.getColor(this, R.color.blue));

            result = findViewById(R.id.result);
            view = findViewById(R.id.view);
            priceSeekBar = findViewById(R.id.price_seekbar);
            sliderValue = findViewById(R.id.slider_value);
            about_stage = findViewById(R.id.about_stage);
            ImageView back_btn_egfrresult = findViewById(R.id.back_btn_egfrresult);
            TextView tv_doctor_consult = findViewById(R.id.tv_doctor_consult);


            back_btn_egfrresult.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(egfrresult.this, egfr.class);
                    startActivity(intent);
                }
            });


            String first_stage = "<h1>CKD Stage 1:</h1>" +
                    "<p> Kidney damage with normal or high GFR</p>" +
                    "<p><b>GFR Range:</b> ≥ 90 mL/min/1.73 m²</p>" +
                    "<p><b>Description:</b> Kidneys are functioning normally, but there may be signs of kidney damage (e.g., protein in urine or structural abnormalities).\n</p>" +
                    "<p><b><u>Advice:</u></b></p>" +
                    "<p><li> Maintain a healthy lifestyle (balanced diet, regular exercise).</li></p>" +
                    "<p><li> Control blood pressure (aim for &lt; 130/80 mmHg) and blood sugar levels.</li></p>" +
                    "<p><li> Avoid nephrotoxic medications (e.g., NSAIDs) without medical advice.\n</li></p>" +
                    "<p><li> Follow up regularly with a nephrologist or healthcare provider.\n</li></p>";


            String second_stage = "<h1>CKD Stage 2:</h1>" +
                    "<p> Mild reduction in kidney function\n</p>" +
                    "<p><b>GFR Range:</b> 60–89 mL/min/1.73 m²\n</p>" +
                    "<p><b>Description:</b> Mild loss of kidney function with evidence of kidney damage.\n</p>" +
                    "<p><b><u>Advice:</u></b></p>" +
                    "<p><li> Continue monitoring kidney function and managing conditions like diabetes or hypertension.\n</li></p>" +
                    "<p><li> Adopt a low-sodium, kidney-friendly diet.\n</li></p>" +
                    "<p><li> Stay hydrated, but avoid overhydration.\n</li></p>" +
                    "<p><li> Avoid smoking and excessive alcohol consumption.\n</li></p>";


            String thard_stage_a = "<h1>CKD Stage 3a:</h1>" +
                    "<p> Moderate reduction in kidney function\n</p>" +
                    "<p><b>GFR Range:</b> 45–59 mL/min/1.73m²\n</p>" +
                    "<p><b>Description:</b> Mild to moderate kidney damage with a slight decrease in kidney function. Many patients remain asymptomatic, but early signs of complications may appear.</p>" +
                    "<p><b><u>Advice:</u></b></p>" +
                    "<p><li> Regular check-ups with your doctor (blood tests for eGFR, creatinine, and urine tests for protein).</li></p>" +
                    "<p><li> Aim for <130/80 mmHg (if advised by your doctor).</li></p>" +
                    "<p><li> Use ACE inhibitors or ARBs if prescribed (these protect kidneys).</li></p>" +
                    "<p><li> Keep blood sugar levels well-controlled to reduce kidney damage.</li></p>" +
                    "<p><li> Reduce salt intake (avoid processed foods).</li></p>" +
                    "<p><li> Control protein intake (moderate consumption, especially animal protein).</li></p>";

            String thard_stage_b = "<h1>CKD Stage 3b:</h1>" +
                    "<p> Moderate To Severe reduction in kidney function\n</p>" +
                    "<p><b>GFR Range:</b> 30–44 mL/min/1.73m²\n</p>" +
                    "<p><b>Description:</b> Moderate to severe kidney damage. Symptoms are more likely and complications such as high blood pressure, anemia, and bone disorders may develop.\n</p>" +
                    "<p><b><u>Advice:</u></b></p>" +
                    "<p><li> Regular check-ups with your doctor or nephrologist.</li></p>" +
                    "<p><li> Routine blood tests (eGFR, creatinine, electrolytes) and urine tests.</li></p>" +
                    "<p><li> Monitor blood pressure, as high BP can worsen kidney disease.</li></p>" +
                    "<p><li> Control diabetes (if present) by maintaining good blood sugar levels.</li></p>" +
                    "<p><li> Keep blood pressure in check (target: <130/80 mmHg).</li></p>" +
                    "<p><li> Manage cholesterol levels to prevent cardiovascular disease.</li></p>";

            String forth_stage = "<h1>CKD Stage 4:</h1>" +
                    "<p> Severe reduction in kidney function\n</p>" +
                    "<p><b>GFR Range:</b> 15–29 mL/min/1.73 m²\n</p>" +
                    "<p><b>Description:</b> Significant loss of kidney function; symptoms like swelling, nausea, and difficulty concentrating may occur.\n</p>" +
                    "<p><b><u>Advice:</u></b></p>" +
                    "<p><li> Consult a nephrologist to discuss potential treatments and preparation for kidney replacement therapy (e.g., dialysis or transplant).\n</li></p>" +
                    "<p><li> Focus on a low-protein, low-sodium diet.\n</li></p>" +
                    "<p><li> Avoid high-potassium and high-phosphorus foods unless recommended.\n</li></p>" +
                    "<p><li> Monitor and treat complications like high blood pressure, acidosis, or anemia.\n</li></p>";


            String fifth_stage = "<h1>CKD Stage 5:</h1>" +
                    "<p> Kidney failure (end-stage renal disease, ESRD)\n</p>" +
                    "<p><b>GFR Range:</b> &lt;15 mL/min/1.73 m²\n</p>" +
                    "<p><b>Description:</b> Kidneys can no longer support the body’s needs; dialysis or transplantation is often required.\n</p>" +
                    "<p><b><u>Advice:</u></b></p>" +
                    "<p><li> Begin dialysis or consider kidney transplant options.\n</li></p>" +
                    "<p><li> Continue strict dietary and fluid intake recommendations.\n</li></p>" +
                    "<p><li> Monitor for signs of complications like infections or fluid overload.\n</li></p>" +
                    "<p><li> Seek mental health support to cope with lifestyle changes.\n</li></p>";


            String doctor_consult = "<h1>When to Contact a Doctor\n</h1>" +
                    "<p>Sudden or severe swelling\n" +
                    "Difficulty breathing or shortness of breath\n" +
                    "Persistent fatigue or weakness\n" +
                    "Changes in urine output or dark/bloody urine\n" +
                    "Severe muscle cramps</p>";


            // Retrieve the eGFR value from the Intent
            double eGFR = getIntent().getDoubleExtra("eGFRValue", 0.0);

            // Display the result
            result.setText(String.format("eGFR: %.2f mL/min/1.73m²", eGFR));
            result.setTextColor(Color.WHITE);
            result.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);


            //for dispaly the drawable and text
            if (eGFR <= 15) {
                view.setBackgroundResource(R.drawable.fifth_stage);
                priceSeekBar.setProgress(5);
                about_stage.setText(Html.fromHtml(fifth_stage, Html.FROM_HTML_MODE_LEGACY));
                tv_doctor_consult.setText(Html.fromHtml(doctor_consult, Html.FROM_HTML_MODE_LEGACY));
            } else if (eGFR <= 29 && eGFR >= 15) {
                view.setBackgroundResource(R.drawable.forth_stage);
                priceSeekBar.setProgress(22);
                about_stage.setText(Html.fromHtml(forth_stage, Html.FROM_HTML_MODE_LEGACY));
                tv_doctor_consult.setText(Html.fromHtml(doctor_consult, Html.FROM_HTML_MODE_LEGACY));
            } else if (eGFR <= 44 && eGFR >= 30) {
                view.setBackgroundResource(R.drawable.thrd_stage_b);
                priceSeekBar.setProgress(40);
                about_stage.setText(Html.fromHtml(thard_stage_b, Html.FROM_HTML_MODE_LEGACY));
                tv_doctor_consult.setText(Html.fromHtml(doctor_consult, Html.FROM_HTML_MODE_LEGACY));
            } else if (eGFR >= 45 && eGFR <= 59) {
                view.setBackgroundResource(R.drawable.thrd_stage_a);
                priceSeekBar.setProgress(57);
                about_stage.setText(Html.fromHtml(thard_stage_a, Html.FROM_HTML_MODE_LEGACY));
                tv_doctor_consult.setText(Html.fromHtml(doctor_consult, Html.FROM_HTML_MODE_LEGACY));
            } else if (eGFR <= 89 && eGFR >= 60) {
                view.setBackgroundResource(R.drawable.send_stage);
                priceSeekBar.setProgress(75);
                about_stage.setText(Html.fromHtml(second_stage, Html.FROM_HTML_MODE_LEGACY));
                tv_doctor_consult.setText(Html.fromHtml(doctor_consult, Html.FROM_HTML_MODE_LEGACY));
            } else {
                view.setBackgroundResource(R.drawable.first_stage);
                priceSeekBar.setProgress(90);
                about_stage.setText(Html.fromHtml(first_stage, Html.FROM_HTML_MODE_LEGACY));
                tv_doctor_consult.setText(Html.fromHtml(doctor_consult, Html.FROM_HTML_MODE_LEGACY));
            }

//        Drawable thumb = ContextCompat.getDrawable(this, R.drawable.thumb_icon);
//        if (thumb != null) {
//            thumb.setBounds(0, 0, thumb.getIntrinsicWidth(), thumb.getIntrinsicHeight());
//            priceSeekBar.setThumb(thumb);
//        }

            priceSeekBar.setThumbOffset(0);

            priceSeekBar.setThumb(ContextCompat.getDrawable(this, R.drawable.thumb_icon));

            priceSeekBar.setProgressDrawable(ContextCompat.getDrawable(this, R.drawable.process));

            priceSeekBar.setOnSeekBarChangeListener(null);

            priceSeekBar.setOnTouchListener((v, event) -> true); // Consume all touch events


            // Update value dynamically when SeekBar is adjusted
            priceSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {


                @Override
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {

                }

                @Override
                public void onStartTrackingTouch(SeekBar seekBar) {
                    // Optional: Add logic if needed
                }

                @Override
                public void onStopTrackingTouch(SeekBar seekBar) {
                    // Optional: Add logic if needed
                }
            });

        }
    }
}