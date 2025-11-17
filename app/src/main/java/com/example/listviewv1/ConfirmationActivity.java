package com.example.listviewv1;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation); // Assure-toi que le layout existe

        Button btnRespond = findViewById(R.id.btnRespond);
        btnRespond.setOnClickListener(v -> showConfirmationDialog());
    }

    private void showConfirmationDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Confirmation")
                .setMessage("Votre réponse :")
                .setPositiveButton("Oui", (dialog, id) -> showResult("Vous utilisez Outlook"))
                .setNegativeButton("Non", (dialog, id) -> showResult("Vous n'utilisez pas Outlook"))
                .create()
                .show();
    }

    private void showResult(String message) {
        new AlertDialog.Builder(this)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .create()
                .show();
    }
}
