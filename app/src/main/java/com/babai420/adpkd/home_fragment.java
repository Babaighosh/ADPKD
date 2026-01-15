package com.babai420.adpkd;

import android.content.Intent;
import android.os.Bundle;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;


public class home_fragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_home_fragment, container, false);

        CardView egfr_btn = view.findViewById(R.id.egfr_btn);
        ImageView card_adpkd = view.findViewById(R.id.card_adpkd);
        ImageView profile_img = view.findViewById(R.id.profile_img);
        TextView about_home = view.findViewById(R.id.about_home);
        TextView about_kidney = view.findViewById(R.id.about_kidney);
        TextView about_eGFR = view.findViewById(R.id.about_eGFR);
        TextView about_adpkd = view.findViewById(R.id.about_adpkd);

        CardView test12 = view.findViewById(R.id.test12);
        test12.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(requireActivity(),test.class);
                startActivity(intent);
            }
        });

        String about_kidney_text = "<h1>Fundamental Of Human Kidney</h1>" +
                "<p> The human kidney is a vital bean-shaped organ responsible for filtering blood, " +
                "removing waste products, and balancing fluids, electrolytes, and <u>pH</u> in the body.</p>" ;
        about_kidney.setText(Html.fromHtml(about_kidney_text, Html.FROM_HTML_MODE_LEGACY));

        String about_eGFR_text = "<h1>What Is eGFR Calculator ?</h1>" +
                "<p> An eGFR calculator is a tool used to estimate how well your kidneys are filtering blood. " +
                "It uses your creatinine level, age, sex, and sometimes race to calculate your estimated glomerular filtration rate (eGFR).</p>" +
                "<p><b>Key Points:</b></p>" +
                "<ul style='padding-left: 20px;'>" +
                "<li style='margin-left: 10px;'> eGFR shows how well the kidneys are working.</li>" +
                "<li style='margin-left: 10px;'> Normal eGFR: 90–120 mL/min/1.73 m²</li>" +
                "<li style='margin-left: 10px;'> Lower eGFR may indicate kidney disease.</li>" +
                "<li style='margin-left: 10px;'> Used in diagnosing, monitoring, and managing chronic kidney disease (CKD).</li>" +
                "</ul>" +
                "<p>Doctors use it to check kidney health and guide treatment decisions.</p>";
        about_eGFR.setText(Html.fromHtml(about_eGFR_text, Html.FROM_HTML_MODE_LEGACY));

        String about_adpkd_text = "<h1>What Is ADPKD Kidney Disease ?</h1>" +
                "<p><b>ADPKD</b> <u>(Autosomal Dominant Polycystic Kidney Disease)</u> is a genetic kidney disorder where fluid-filled cysts grow in the kidneys. " +
                "Over time, these cysts cause the kidneys to enlarge and lose function, leading to chronic kidney disease or even kidney failure.</p>" +
                "<p><b>Key Points:</b></p>" +
                "<ul style='padding-left: 20px;'>" +
                "<li style='margin-left: 10px;'> Inherited from a parent (dominant gene).</li>" +
                "<li style='margin-left: 10px;'> Normal eGFR: Symptoms: high blood pressure, kidney pain, blood in urine.</li>" +
                "<li style='margin-left: 10px;'> Diagnosed with imaging (ultrasound, CT, MRI).</li>" +
                "<li style='margin-left: 10px;'> No cure, but can be managed with medication and lifestyle changes.</li>" +
                "<li style='margin-left: 10px;'> May eventually require dialysis or kidney transplant.</li>" +
                "</ul>";
        about_adpkd.setText(Html.fromHtml(about_adpkd_text, Html.FROM_HTML_MODE_LEGACY));


                String about_home_text = "<p> Your kidneys are two bean-shaped organs that filter your blood to remove waste and harmful elements." +
                " But many times kidney disease occurs due to neglect or genetic factors. " +
                "And our app help to you monitor your kidney condition through <b>eGFR</b> Calculator,<b>ADPKD</b> Prediction, etc.</p>" ;
        about_home.setText(Html.fromHtml(about_home_text, Html.FROM_HTML_MODE_LEGACY));

        profile_img.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(requireActivity(),user_profile.class);
                startActivity(intent);
            }
        });

        card_adpkd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(requireActivity(),adpkd_card.class);
                startActivity(intent);
            }
        });

        egfr_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(requireActivity(),egfr.class);
                startActivity(intent);
            }
        });


        return view;
    }
}