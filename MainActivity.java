package com.example.simpleterminal;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class MainActivity extends Activity {
    private EditText cmdInput;
    private TextView outputText;
    private ScrollView scrollView;
    private Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(16, 16, 16, 16);
        layout.setBackgroundColor(0xFF000000);

        outputText = new TextView(this);
        outputText.setTextColor(0xFF00FF00);
        outputText.setTextSize(12);
        outputText.setPadding(8, 8, 8, 8);
        outputText.setBackgroundColor(0xFF111111);
        outputText.setText("Ready...\n");
        
        scrollView = new ScrollView(this);
        scrollView.addView(outputText);
        layout.addView(scrollView);

        cmdInput = new EditText(this);
        cmdInput.setHint("$ command...");
        cmdInput.setTextColor(0xFF00FF00);
        cmdInput.setHintTextColor(0xFF666666);
        cmdInput.setBackgroundColor(0xFF111111);

        Button sendBtn = new Button(this);
        sendBtn.setText("Run");
        sendBtn.setOnClickListener(v -> runCommand());

        layout.addView(cmdInput);
        layout.addView(sendBtn);
        setContentView(layout);
    }
    
    private void runCommand() {
        String cmd = cmdInput.getText().toString();
        outputText.append("$ " + cmd + "\n");
        cmdInput.setText("");
    }
}
