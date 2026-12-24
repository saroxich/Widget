package com.wid.widget;

import android.app.Activity;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class ScheduleActivity extends Activity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(0xFF111318);
        int pad = dp(16);
        root.setPadding(pad, pad * 2, pad, pad);

        TextView tv = new TextView(this);
        tv.setText(Schedule.full());
        tv.setTextColor(0xFFE8EAED);
        tv.setTextSize(15f);
        root.addView(tv);

        ScrollView sc = new ScrollView(this);
        sc.addView(root);
        setContentView(sc);
    }

    private int dp(int v) {
        return Math.round(getResources().getDisplayMetrics().density * v);
    }
}
