Java
package com.mugdun.vpn;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.rgb(5, 15, 35));
        layout.setPadding(30, 30, 30, 30);

        TextView title = new TextView(this);
        title.setText("MUGDUN VPN");
        title.setTextSize(30);
        title.setTextColor(Color.GREEN);
        title.setGravity(Gravity.CENTER);

        TextView status = new TextView(this);
        status.setText("Your connection. Your privacy.");
        status.setTextSize(17);
        status.setTextColor(Color.WHITE);
        status.setGravity(Gravity.CENTER);

        Button connect = new Button(this);
        connect.setText("CONNECT");
        connect.setTextColor(Color.BLACK);

        layout.addView(title);
        layout.addView(status);
        layout.addView(connect);

        setContentView(layout);
    }
}
