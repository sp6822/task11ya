package com.example.task11ya;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.example.task11ya.R;

import java.util.Random;

/**
 * Main Activity for the Dialogs Task.
 * Includes 5 types of Alert Dialogs and random color logic.
 * @author Shelly
 * @version 1.0
 */
public class MainActivity extends AppCompatActivity {

    private ConstraintLayout mainLayout;
    private Button b1, b2, b3, b4, b5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mainLayout = findViewById(R.id.main);
        b1 = findViewById(R.id.btn1);
        b2 = findViewById(R.id.btn2);
        b3 = findViewById(R.id.btn3);
        b4 = findViewById(R.id.btn4);
        b5 = findViewById(R.id.btn5);

        // 1. Message only
        b1.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("Message")
                .setMessage("Simple message dialog")
                .setCancelable(false).show());

        // 2. Message with Illustration (Icon)
        b2.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("Icon Dialog")
                .setMessage("This dialog has an illustration.")
                .setIcon(R.mipmap.ic_launcher) // This is the "Icon" required
                .setCancelable(false).show());

        // 3. Message, Illustration and Close button
        b3.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("Interactive")
                .setMessage("Message with icon and close button")
                .setIcon(R.mipmap.ic_launcher)
                .setPositiveButton("Close", null)
                .setCancelable(false).show());

        // 4. Random color and Close (2 buttons)
        b4.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("Color Changer")
                .setMessage("Change to random color or close")
                .setPositiveButton("Random Color", (d, w) -> setRandomColor())
                .setNegativeButton("Close", null)
                .setCancelable(false).show());

        // 5. Random color, Reset White and Close (3 buttons)
        b5.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("Advanced Settings")
                .setMessage("Choose background action")
                .setPositiveButton("Random", (d, w) -> setRandomColor())
                .setNeutralButton("Reset White", (d, w) -> mainLayout.setBackgroundColor(Color.WHITE))
                .setNegativeButton("Close", null)
                .setCancelable(false).show());
    }

    private void setRandomColor() {
        Random rnd = new Random();
        int color = Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
        mainLayout.setBackgroundColor(color);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_activity, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_credits) {
            startActivity(new Intent(this, Credits.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}