package com.example.fragmentassignment;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.text.TextUtils;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

public class setting extends Fragment {

    EditText name, email, password;
    RadioGroup rg;
    RadioButton rbLight, rbDark;

    Button saveinfo, resetinfo;
    SharedPreferences sharedPreferences;

    public setting() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        Toast.makeText(getActivity(), "Setting Fragment!", Toast.LENGTH_SHORT).show();

        View view = inflater.inflate(R.layout.fragment_setting, container, false);

        // find views
        name = view.findViewById(R.id.name);
        email = view.findViewById(R.id.email_id);
        password = view.findViewById(R.id.password);
        rg = view.findViewById(R.id.radioGroup);
        rbLight = view.findViewById(R.id.light);
        rbDark = view.findViewById(R.id.dark);
        saveinfo = view.findViewById(R.id.saveinfo);
        resetinfo = view.findViewById(R.id.resetinfo);

        sharedPreferences = getActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);

        loadPreference();

        saveinfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                savePreference();
            }
        });

        resetinfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetPreference();
            }
        });

        return view;
    }

    private void savePreference() {
        String username = name.getText().toString().trim();
        String useremail = email.getText().toString().trim();
        String userpassword = password.getText().toString().trim();

        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(useremail) || TextUtils.isEmpty(userpassword)) {
            Toast.makeText(getActivity(), "All Fields are Required!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(useremail).matches()) {
            Toast.makeText(getActivity(), "Enter a Valid Email", Toast.LENGTH_SHORT).show();
            return;
        }

        // determine selected theme
        int selectedId = rg.getCheckedRadioButtonId();
        String radio = "Light"; // default
        if (selectedId == rbDark.getId()) {
            radio = "Dark";
        } else if (selectedId == rbLight.getId()) {
            radio = "Light";
        } else {
            // no radio selected — you can prompt user or default to Light
            // Toast.makeText(getActivity(), "Please select a theme", Toast.LENGTH_SHORT).show();
            // return;
        }

        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("username", username);
        editor.putString("email", useremail);
        editor.putString("password", userpassword);
        editor.putString("Theme", radio);
        editor.apply();

        Toast.makeText(getActivity(), "Preferences Saved!", Toast.LENGTH_SHORT).show();
    }

    private void resetPreference() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();

        name.setText("");
        email.setText("");
        password.setText("");
        // clear radio selection
        rg.clearCheck();

        Toast.makeText(getActivity(), "Preferences Reset!", Toast.LENGTH_SHORT).show();
    }

    private void loadPreference() {
        name.setText(sharedPreferences.getString("username", ""));
        email.setText(sharedPreferences.getString("email", ""));
        password.setText(sharedPreferences.getString("password", ""));
        String theme = sharedPreferences.getString("Theme", "Light");

        if ("Dark".equalsIgnoreCase(theme)) {
            rbDark.setChecked(true);
        } else {
            rbLight.setChecked(true);
        }
    }
}