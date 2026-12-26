
package com.tradeai.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout main;

    int bg = Color.rgb(10, 15, 24);
    int gold = Color.rgb(220, 177, 82);
    int panel = Color.rgb(24, 33, 47);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(20, 35, 20, 20);
        main.setBackgroundColor(bg);

        TextView title = new TextView(this);
        title.setText("TRADE AI");
        title.setTextSize(32);
        title.setTextColor(gold);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("SMART TRADING PLATFORM");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);

        main.addView(title);
        main.addView(subtitle);

        addSpace();

        addCard("GOLD XAUUSD", "Waiting for live price");
        addCard("USOIL", "Waiting for live price");
        addCard("BITCOIN BTCUSD", "Waiting for live price");
        addCard("EURUSD", "Waiting for live price");

        addSpace();

        TextView ai = new TextView(this);
        ai.setText("AI TRADING ANALYSIS");
        ai.setTextColor(gold);
        ai.setTextSize(20);
        ai.setTypeface(null, Typeface.BOLD);

        main.addView(ai);

        Button analyze = new Button(this);
        analyze.setText("START AI ANALYSIS");

        analyze.setOnClickListener(v ->
            Toast.makeText(this,
            "Market data connection required",
            Toast.LENGTH_LONG).show()
        );

        main.addView(analyze);

        setContentView(main);
    }

    void addCard(String name, String price) {
        TextView card = new TextView(this);
        card.setText(name + "\n" + price);
        card.setTextColor(Color.WHITE);
        card.setTextSize(17);
        card.setPadding(20, 22, 20, 22);
        card.setBackgroundColor(panel);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                -1, -2
            );

        params.setMargins(0, 10, 0, 10);
        main.addView(card, params);
    }

    void addSpace() {
        Space space = new Space(this);
        main.addView(space,
            new LinearLayout.LayoutParams(1, 20));
    }
}
