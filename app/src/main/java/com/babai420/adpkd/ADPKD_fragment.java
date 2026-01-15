package com.babai420.adpkd;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;


public class ADPKD_fragment extends Fragment {


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_a_d_p_k_d_fragment, container, false);

        EditText number_of_cyst = view.findViewById(R.id.number_of_cyst);
        EditText age = view.findViewById(R.id.age);
        Spinner spinner = view.findViewById(R.id.spinner);
        Spinner spinner2 = view.findViewById(R.id.spinner2);
        Spinner spinner3 = view.findViewById(R.id.spinner3);
        Spinner spinner4 = view.findViewById(R.id.spinner4);
        EditText kidney_size = view.findViewById(R.id.kidney_size);
        EditText blood_pressure = view.findViewById(R.id.blood_pressure);
        EditText serum_creatinine_adpkd = view.findViewById(R.id.serum_creatinine_adpkd);
        EditText gfr_value = view.findViewById(R.id.gfr_value);
        ImageView back_btn_adpkd = view.findViewById(R.id.back_btn_adpkd);


        back_btn_adpkd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(requireActivity(),home.class);
                startActivity(intent);
            }
        });

    return view;
    }
}