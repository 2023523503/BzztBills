package com.assignment.bzztbills;

import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
import android.content.Intent;
import java.util.ArrayList;

public class ListActivity extends AppCompatActivity {

    ListView listView;
    Button btnBackMenu;
    BillDatabase db;
    ArrayList<Integer> ids = new ArrayList<>();
    ArrayList<String> items = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        listView = findViewById(R.id.listBills);
        btnBackMenu = findViewById(R.id.btnBackMenu);
        db = new BillDatabase(this);

        loadBills();

        listView.setOnItemClickListener((parent, view, pos, id) -> {
            int selectedId = ids.get(pos);
            Intent i = new Intent(ListActivity.this, DetailActivity.class);
            i.putExtra("bill_id", selectedId);
            startActivity(i);
        });

        btnBackMenu.setOnClickListener(v ->
                startActivity(new Intent(ListActivity.this, MainActivity.class))
        );
    }

    private void loadBills() {
        Cursor c = db.getReadableDatabase().rawQuery(
                "SELECT id, month, finalCost FROM bills ORDER BY id DESC", null);

        ids.clear();
        items.clear();

        while (c.moveToNext()) {
            ids.add(c.getInt(0));
            String month = c.getString(1);
            double cost = c.getDouble(2);

            items.add(month + "  →  RM " + String.format("%.2f", cost));
        }
        c.close();

        listView.setAdapter(new BillAdapter(this, items));
    }
}
