package de.maddinhe.displaycompanion;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {
    private TextView clock;
    private TextView date;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(24, 24, 24, 24);
        root.setBackgroundColor(Color.rgb(18, 24, 32));

        TextView title = new TextView(this);
        title.setText("HelmetDisplay");
        title.setTextColor(Color.WHITE);
        title.setTextSize(28);
        title.setGravity(Gravity.CENTER);

        clock = new TextView(this);
        clock.setTextColor(Color.rgb(110, 220, 180));
        clock.setTextSize(56);
        clock.setGravity(Gravity.CENTER);

        date = new TextView(this);
        date.setTextColor(Color.LTGRAY);
        date.setTextSize(16);
        date.setGravity(Gravity.CENTER);

        TextView note = new TextView(this);
        note.setText("Erster App-Prototyp\nBLE-Verbindung, Benachrichtigungen und Layout-Editor sind noch nicht enthalten.");
        note.setTextColor(Color.LTGRAY);
        note.setTextSize(14);
        note.setGravity(Gravity.CENTER);
        note.setPadding(0, 32, 0, 0);

        root.addView(title);
        root.addView(clock);
        root.addView(date);
        root.addView(note);
        setContentView(root);
        updateClock();
    }

    private void updateClock() {
        Date now = new Date();
        clock.setText(new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(now));
        date.setText(new SimpleDateFormat("EEEE, dd.MM.yyyy", Locale.getDefault()).format(now));
        clock.postDelayed(this::updateClock, 1000);
    }
}
