package com.assignment.bzztbills;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BillDatabase extends SQLiteOpenHelper {

    public BillDatabase(Context context) {
        super(context, "bzztbills.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE bills (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "month TEXT," +
                        "units INTEGER," +
                        "rebate REAL," +
                        "total REAL," +
                        "finalCost REAL)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {}

    public void insertBill(String m, int u, double r, double t, double f) {
        getWritableDatabase().execSQL(
                "INSERT INTO bills (month, units, rebate, total, finalCost) VALUES (?, ?, ?, ?, ?)",
                new Object[]{m, u, r, t, f}
        );
    }
}
