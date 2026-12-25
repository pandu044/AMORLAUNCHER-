package com.amor.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    private final int BG = Color.rgb(10, 10, 12);
    private final int RED = Color.rgb(220, 35, 55);
    private final int WHITE = Color.WHITE;
    private final int GRAY = Color.rgb(160, 160, 170);

    private LinearLayout root;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);

        buildInterface();
    }

    private TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        return t;
    }

    private void buildInterface() {

        ScrollView scroll = new ScrollView(this);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 35, 24, 25);
        root.setBackgroundColor(BG);

        scroll.addView(root);
        setContentView(scroll);

        TextView logo = text("AMOR", 34, RED);
        logo.setTypeface(null, Typeface.BOLD);
        root.addView(logo);

        root.addView(text(
            "MINECRAFT JAVA LAUNCHER",
            12, GRAY
        ));

        addSpace(35);

        TextView welcome = text(
            "Welcome to AmorLauncher",
            23, WHITE
        );
        welcome.setTypeface(null, Typeface.BOLD);
        root.addView(welcome);

        addSpace(8);

        root.addView(text(
            "Your Minecraft adventure starts here.",
            13, GRAY
        ));

        addSpace(35);

        addSection("GAME VERSION");
        addCard("Minecraft Java 1.21.11");

        addSpace(15);

        addSection("MOD LOADER");
        addCard("Fabric");

        addSpace(15);

        addSection("DEVICE");
        addCard("Android ARM");

        addSpace(30);

        Button play = new Button(this);
        play.setText("PLAY");
        play.setTextColor(WHITE);
        play.setTextSize(18);
        play.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(RED)
        );

        root.addView(play,
            new LinearLayout.LayoutParams(
                -1, 60
            )
        );

        play.setOnClickListener(v ->
            Toast.makeText(
                this,
                "Game engine belum dipasang.",
                Toast.LENGTH_LONG
            ).show()
        );

        addSpace(15);

        Button settings = new Button(this);
        settings.setText("SETTINGS");
        settings.setTextColor(WHITE);

        root.addView(settings,
            new LinearLayout.LayoutParams(
                -1, 55
            )
        );

        settings.setOnClickListener(v ->
            Toast.makeText(
                this,
                "Pengaturan akan dibuat pada tahap berikutnya.",
                Toast.LENGTH_SHORT
            ).show()
        );

        addSpace(35);

        root.addView(text(
            "AMORLAUNCHER 0.1.0",
            11, GRAY
        ));
    }

    private void addSection(String title) {
        TextView t = text(title, 12, RED);
        t.setGravity(Gravity.LEFT | Gravity.CENTER_VERTICAL);
        root.addView(t);
    }

    private void addCard(String value) {
        TextView t = text(value, 15, WHITE);
        t.setBackgroundColor(Color.rgb(30, 30, 35));
        t.setPadding(15, 18, 15, 18);

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);

        p.topMargin = 8;
        root.addView(t, p);
    }

    private void addSpace(int height) {
        View space = new View(this);
        root.addView(space,
            new LinearLayout.LayoutParams(1, height)
        );
    }
}
