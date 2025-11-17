package com.example.fragmentassignment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class profile extends Fragment {

    TextView info;
    Button showinfo;

    public profile() {
        // Required empty public constructor
    }

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        Toast.makeText(getActivity(), "Profile Fragment!", Toast.LENGTH_SHORT).show();

        View view = inflater.inflate(R.layout.fragment_profile, container, false);


        showinfo=view.findViewById(R.id.showinfo);
        info=view.findViewById(R.id.info);


        showinfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadData();
            }
        });



        return view;
    }

    private void loadData() {
        SharedPreferences sp = getActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        String username= sp.getString("username","Not Set");
        String email=sp.getString("email","Not Set");
        String password=sp.getString("password","Not Set");
        String radio=sp.getString("Theme","Not Set");



        StringBuilder builder=new StringBuilder();
        builder.append("Username: "+ username +"\n");
        builder.append("Email: "+ email +"\n");
        builder.append("Password: "+ password +"\n");
        builder.append("Theme:"+ radio +" \n");

        info.setText(builder.toString());

        Toast.makeText(getActivity(), "Information loaded.", Toast.LENGTH_SHORT).show();





    }
}