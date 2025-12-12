package com.assignment.bzztbills;

import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;

public class DetailActivity extends AppCompatActivity {

    TextView textDetails;
    BillDatabase db;
    Button btnBackList, btnBackMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        textDetails = findViewById(R.id.textDetail);
        btnBackList = findViewById(R.id.btnBackList);
        btnBackMenu = findViewById(R.id.btnBackMenu);

        db = new BillDatabase(this);

        int id = getIntent().getIntExtra("bill_id", -1);
        loadDetails(id);

        btnBackList.setOnClickListener(v -> finish());

        btnBackMenu.setOnClickListener(v ->
                startActivity(new Intent(DetailActivity.this, MainActivity.class))
        );
    }

    private void loadDetails(int id) {
        Cursor c = db.getReadableDatabase().rawQuery(
                "SELECT month, units, rebate, total, finalCost FROM bills WHERE id=?",
                new String[]{String.valueOf(id)}
        );

        if (c.moveToFirst()) {
            String month = c.getString(0);
            int units = c.getInt(1);
            double rebate = c.getDouble(2);
            double total = c.getDouble(3);
            double finalCost = c.getDouble(4);

            textDetails.setText(
                    "📅 Month: " + month +
                            "\n⚡ Units: " + units +
                            "\n💸 Rebate: " + rebate + "%" +
                            "\n🧾 Total: RM " + String.format("%.2f", total) +
                            "\n✅ Final Cost: RM " + String.format("%.2f", finalCost)
            );
        }
        c.close();
    }
}
