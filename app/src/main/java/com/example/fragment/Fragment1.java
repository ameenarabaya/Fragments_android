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

public class Fragment1 extends Fragment {
    View view;
    public Fragment1() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view=inflater.inflate(R.layout.fragment_1, container, false);
        Button btn1=view.findViewById(R.id.sendData1btn);
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText edt=view.findViewById(R.id.fragment1Data);
                Bundle data= new Bundle();
                data.putString("df1", edt.getText().toString());
                getParentFragmentManager().setFragmentResult("datafromf1", data);
                edt.setText("");
            }
        });
        getParentFragmentManager().setFragmentResultListener("datafromf2", this, new FragmentResultListener() {
            @Override
            public void onFragmentResult(@NonNull String requestKey, @NonNull Bundle result) {
                String data = result.getString("df2");
                TextView txtv=view.findViewById(R.id.dataFrom2);
                txtv.setText(data);
            }
        });


        return view;
    }
}
