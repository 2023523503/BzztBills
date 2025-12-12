package com.assignment.bzztbills;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import android.content.Intent;

public class CalculateActivity extends AppCompatActivity {

    Spinner spinnerMonth;
    EditText inputUnits, inputRebate;
    TextView txtTotal, txtFinal;
    Button btnCalculateSave, btnViewBills, btnBackMenu;

    BillDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculate);

        spinnerMonth = findViewById(R.id.spinnerMonth);
        inputUnits = findViewById(R.id.inputUnits);
        inputRebate = findViewById(R.id.inputRebate);
        txtTotal = findViewById(R.id.txtTotal);
        txtFinal = findViewById(R.id.txtFinal);

        btnCalculateSave = findViewById(R.id.btnCalculateSave);
        btnViewBills = findViewById(R.id.btnViewBills);
        btnBackMenu = findViewById(R.id.btnBackMenu);

        db = new BillDatabase(this);

        String[] months = {
                "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                months
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMonth.setAdapter(adapter);

        btnCalculateSave.setOnClickListener(v -> calculateAndSave());
        btnViewBills.setOnClickListener(v ->
                startActivity(new Intent(CalculateActivity.this, ListActivity.class))
        );
        btnBackMenu.setOnClickListener(v -> finish());
    }

    private double calculateTotalCharges(int units) {
        double total = 0;

        if (units <= 200) {
            total = units * 0.218;
        } else if (units <= 300) {
            total = (200 * 0.218) +
                    ((units - 200) * 0.334);
        } else if (units <= 600) {
            total = (200 * 0.218) +
                    (100 * 0.334) +
                    ((units - 300) * 0.516);
        } else {
            total = (200 * 0.218) +
                    (100 * 0.334) +
                    (300 * 0.516) +
                    ((units - 600) * 0.546);
        }

        return total;
    }

    private void calculateAndSave() {
        String unitsStr = inputUnits.getText().toString().trim();
        String rebateStr = inputRebate.getText().toString().trim();

        if (unitsStr.isEmpty() || rebateStr.isEmpty()) {
            Toast.makeText(this, "Please enter units and rebate!", Toast.LENGTH_SHORT).show();
            return;
        }

        int units = Integer.parseInt(unitsStr);
        double rebatePercent = Double.parseDouble(rebateStr);

        if (rebatePercent < 0 || rebatePercent > 5) {
            Toast.makeText(this, "Rebate must be between 0% and 5%", Toast.LENGTH_SHORT).show();
            return;
        }

        String month = spinnerMonth.getSelectedItem().toString();

        double total = calculateTotalCharges(units);

        double rebateAmount = total * (rebatePercent / 100);
        double finalCost = total - rebateAmount;

        txtTotal.setText("RM " + String.format("%.2f", total));
        txtFinal.setText("RM " + String.format("%.2f", finalCost));

        db.getWritableDatabase().execSQL(
                "INSERT INTO bills (month, units, rebate, total, finalCost) VALUES (?, ?, ?, ?, ?)",
                new Object[]{month, units, rebatePercent, total, finalCost}
        );

        Toast.makeText(this, "Bill Calculated & Saved!", Toast.LENGTH_SHORT).show();

        spinnerMonth.setSelection(0);
        inputUnits.setText("");
        inputRebate.setText("");
    }
}
