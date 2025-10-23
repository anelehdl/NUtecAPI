package com.eduvos.nutec;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.content.Context;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

    private TextView welcomeTextView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Find the TextView by its ID
        welcomeTextView = view.findViewById(R.id.welcome_text);

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Get SharedPreferences
        // Use requireActivity() to get the context safely
        SharedPreferences sharedPreferences = requireActivity().getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);

        // Retrieve the stored user name. Provide a default value in case it's not found.
        String userName = sharedPreferences.getString("userName", "User"); // Default to "User"

        // Set the welcome text
        welcomeTextView.setText("Welcome, " + userName + "!");
    }
}