package com.example.fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentResultListener;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import org.w3c.dom.Text;


public class Fragment2 extends Fragment {
    View view;

    public Fragment2() {
        // Required empty public constructor
    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_2, container, false);
        Button btn = view.findViewById(R.id.sendData2btn);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText edt = view.findViewById(R.id.fragment2Data);
                Bundle data = new Bundle();
                data.putString("df2", edt.getText().toString());
                getParentFragmentManager().setFragmentResult("datafromf2", data);
                edt.setText("");
            }
        });

        getParentFragmentManager().setFragmentResultListener("datafromf1", this, new FragmentResultListener() {
            @Override
            public void onFragmentResult(@NonNull String requestKey, @NonNull Bundle result) {
                String str = result.getString("df1");
                TextView txt = view.findViewById(R.id.dataFrom1);
                txt.setText(str);
            }
        });


        return view;
    }
    }