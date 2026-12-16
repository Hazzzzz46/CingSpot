package com.example.cingspot;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ReportFragment extends Fragment {

    public ReportFragment() {
        super(R.layout.fragment_report);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        EditText etName = view.findViewById(R.id.etName);
        Spinner spCategory = view.findViewById(R.id.spCategory);
        EditText etDescription = view.findViewById(R.id.etDescription);
        Button btnSubmit = view.findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> {
            String name = etName.getText().toString();
            String category = spCategory.getSelectedItem().toString();
            String description = etDescription.getText().toString();

            // display only for now, nothing is sent to the server yet
            Toast.makeText(requireContext(),
                    "Form OK: " + name + ", " + category,
                    Toast.LENGTH_SHORT).show();
        });
    }
}