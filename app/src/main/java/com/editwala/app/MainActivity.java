package com.editwala.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setGravity(android.view.Gravity.CENTER);
        layout.setOrientation(LinearLayout.VERTICAL);

        TextView title = new TextView(this);
        title.setText(R.string.app_name);
        title.setTextSize(28);
        title.setTextAlignment(TextView.TEXT_ALIGNMENT_CENTER);

        TextView message = new TextView(this);
        message.setText(R.string.welcome_message);
        message.setPadding(32, 24, 32, 32);
        message.setTextAlignment(TextView.TEXT_ALIGNMENT_CENTER);

        layout.addView(title);
        layout.addView(message);
        setContentView(layout);
    }
}
