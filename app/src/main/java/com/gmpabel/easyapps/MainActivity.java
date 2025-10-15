package com.gmpabel.easyapps;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private EditText inputName;
    private Button btnGenerate;
    private CardView inputCard, resultCard;
    private AppCompatButton btnCopy, btnShare, btnReset;
    private TextView textResult, textResultLabel;
    private LinearLayout actionButtons;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputName       = findViewById(R.id.inputName);
        btnGenerate     = findViewById(R.id.btnGenerate);
        inputCard       = findViewById(R.id.inputCard);
        resultCard      = findViewById(R.id.resultCard);
        btnCopy         = findViewById(R.id.btnCopy);
        btnShare        = findViewById(R.id.btnShare);
        btnReset        = findViewById(R.id.btnReset);
        textResult      = findViewById(R.id.textResult);
        textResultLabel = findViewById(R.id.textResultLabel);
        actionButtons   = findViewById(R.id.actionButtons);

        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnGenerate.setOnClickListener(v -> {
            String base = inputName.getText().toString().trim();
            if (base.isEmpty()) {
                Toast.makeText(this, "Please enter your name or hobby.", Toast.LENGTH_SHORT).show();
                return;
            }
            String nicknames = generateNicknames(base);
            textResult.setText(nicknames);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        });

        btnCopy.setOnClickListener(v -> {
            String result = textResult.getText().toString();
            if (!result.isEmpty()) {
                ClipboardManager clipboard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("Nicknames", result);
                clipboard.setPrimaryClip(clip);
                Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
            }
        });

        btnShare.setOnClickListener(v -> {
            String result = textResult.getText().toString();
            if (!result.isEmpty()) {
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT, result);
                startActivity(Intent.createChooser(shareIntent, "Share nicknames"));
            }
        });

        btnReset.setOnClickListener(v -> {
            inputName.setText("");
            textResult.setText("");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        });
    }

    // Generates a list of cool nicknames based on input
    private String generateNicknames(String base) {
        base = base.replaceAll("\\s+", "");
        List<String> suffixes = new ArrayList<>();
        suffixes.add("Master");
        suffixes.add("X");
        suffixes.add("Pro");
        suffixes.add("Ninja");
        suffixes.add("King");
        suffixes.add("Queen");
        suffixes.add("Legend");
        suffixes.add("Guru");
        suffixes.add("Champ");
        suffixes.add("Blaze");
        suffixes.add("Storm");
        suffixes.add("Wolf");
        suffixes.add("Tiger");
        suffixes.add("Shadow");
        suffixes.add("Viper");
        suffixes.add("Ace");
        suffixes.add("Jr");
        suffixes.add("Prime");
        suffixes.add("Star");
        suffixes.add("Rider");
        suffixes.add("Nova");
        suffixes.add("Rocket");
        suffixes.add("Craze");
        suffixes.add("Beast");
        suffixes.add("Fox");
        suffixes.add("Pixel");
        suffixes.add("Blade");
        suffixes.add("Blast");
        suffixes.add("Spark");
        suffixes.add("Fire");
        suffixes.add("Light");
        suffixes.add("Skull");
        suffixes.add("Hero");
        suffixes.add("Wizard");
        suffixes.add("Knight");
        suffixes.add("Hawk");
        suffixes.add("Hunter");
        suffixes.add("Breeze");
        suffixes.add("Dragon");
        suffixes.add("Rogue");
        suffixes.add("Phoenix");

        List<String> nicknames = new ArrayList<>();
        Random r = new Random();

        // Always at least 8 Nicknames, random order & suffix
        while (nicknames.size() < 8) {
            String suffix = suffixes.get(r.nextInt(suffixes.size()));
            String nickname = base + suffix;
            if (!nicknames.contains(nickname)) nicknames.add(nickname);
        }

        // Add some variants with prefix, underscores, and numbers
        nicknames.add(smartCapitalize(suffixes.get(r.nextInt(suffixes.size())) + base));
        nicknames.add(base + "_" + suffixes.get(r.nextInt(suffixes.size())));
        nicknames.add(base + r.nextInt(100));
        nicknames.add(base + suffixes.get(r.nextInt(suffixes.size())) + r.nextInt(1000));

        return android.text.TextUtils.join("\n", nicknames);
    }

    // Helper: Capitalize first letter
    private String smartCapitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }
}