package com.assignment.bzztbills;

import android.content.Context;
import android.view.*;
import android.widget.*;
import java.util.List;

public class BillAdapter extends ArrayAdapter<String> {

    public BillAdapter(Context ctx, List<String> data) {
        super(ctx, 0, data);
    }

    @Override
    public View getView(int pos, View convert, ViewGroup parent) {
        if (convert == null) {
            convert = LayoutInflater.from(getContext())
                    .inflate(R.layout.row_bill, parent, false);
        }

        TextView t = convert.findViewById(R.id.textBill);
        t.setText(getItem(pos));

        return convert;
    }
}
