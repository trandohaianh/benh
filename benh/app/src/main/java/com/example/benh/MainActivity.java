package com.example.benh;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.example.benh.R;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private EditText symptomsInput;
    private TextView resultTextView;
    private Button predictButton;

    private Map<String, String[]> diseases;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        symptomsInput = findViewById(R.id.symptomsInput);
        resultTextView = findViewById(R.id.resultTextView);
        predictButton = findViewById(R.id.predictButton);

        diseases = new HashMap<>();
        diseases.put("cảm cúm", new String[]{"Paracetamol", "Vitamin C", "Thuốc ho"});
        diseases.put("đau đầu", new String[]{"Paracetamol", "Ibuprofen"});
        // Thêm các bệnh và thuốc khác...

        predictButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String symptoms = symptomsInput.getText().toString().toLowerCase();
                String result = diagnose(symptoms);
                resultTextView.setText(result);
            }
        });
    }

    private String diagnose(String symptoms) {
        for (Map.Entry<String, String[]> entry : diseases.entrySet()) {
            if (symptoms.contains(entry.getKey())) {
                String medications = String.join(", ", entry.getValue());
                return "Bệnh: " + entry.getKey() + "\nThuốc kê đơn: " + medications;
            }
        }
        return "Không xác định được bệnh.";
    }
}