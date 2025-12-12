package com.assignment.bzztbills;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnCalc = findViewById(R.id.btnCalculate);
        Button btnList = findViewById(R.id.btnHistory);
        Button btnAbout = findViewById(R.id.btnAbout);

        btnCalc.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CalculateActivity.class)));

        btnList.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ListActivity.class)));

        btnAbout.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AboutActivity.class)));
    }
}
