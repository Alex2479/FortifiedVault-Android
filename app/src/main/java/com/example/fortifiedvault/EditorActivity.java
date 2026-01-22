package com.example.fortifiedvault;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditorActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. Setup Security (Block Screenshots)
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE);
        setContentView(R.layout.activity_editor);

        // 2. Define Variables
        EditText etTitle = findViewById(R.id.etTitle);
        EditText etSecret = findViewById(R.id.etSecret);
        Button btnSave = findViewById(R.id.btnSave);
        Button btnDelete = findViewById(R.id.btnDelete);

        ImageButton btnToggleVisible = findViewById(R.id.btnToggleVisible);
        ImageButton btnCopy = findViewById(R.id.btnCopy);

        // 3. LOGIC: Toggle Visibility (Eye Icon) 👁️
        final boolean[] isVisible = {false};

        btnToggleVisible.setOnClickListener(v -> {
            if (isVisible[0]) {
                // Hide the text (dots)
                etSecret.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                isVisible[0] = false;
            } else {
                // Show the text (readable)
                etSecret.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                isVisible[0] = true;
            }
            etSecret.setSelection(etSecret.getText().length());
        });

        // 4. LOGIC: Copy to Clipboard 📋
        btnCopy.setOnClickListener(v -> {
            String secretText = etSecret.getText().toString();
            if (!secretText.isEmpty()) {
                ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("Vault Secret", secretText);
                clipboard.setPrimaryClip(clip);
                Toast.makeText(this, "Copied to Clipboard! 📋", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Nothing to copy!", Toast.LENGTH_SHORT).show();
            }
        });

        // 5. Check for Incoming File (View Mode)
        String incomingTitle = getIntent().getStringExtra("EXTRA_TITLE");

        if (incomingTitle != null) {
            // VIEW MODE
            etTitle.setText(incomingTitle);
            etTitle.setEnabled(false);

            try {
                java.io.FileInputStream fis = openFileInput(incomingTitle + ".txt");
                byte[] bytes = new byte[fis.available()];
                fis.read(bytes);
                fis.close();

                String encryptedContent = new String(bytes);
                String decryptedSecret = EncryptionHelper.decrypt(encryptedContent);
                etSecret.setText(decryptedSecret);

            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this, "Error decrypting file!", Toast.LENGTH_SHORT).show();
            }

            // Show Delete Button
            btnDelete.setVisibility(View.VISIBLE);
            btnDelete.setOnClickListener(v -> {
                boolean deleted = deleteFile(incomingTitle + ".txt");
                if (deleted) {
                    Toast.makeText(this, "Secret Destroyed 💥", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "Error deleting file", Toast.LENGTH_SHORT).show();
                }
            });

        } else {
            // NEW MODE
            btnDelete.setVisibility(View.GONE);
        }

        // 6. Save Button Logic
        btnSave.setOnClickListener(view -> {
            String title = etTitle.getText().toString();
            String secret = etSecret.getText().toString();

            if (title.isEmpty() || secret.isEmpty()) {
                Toast.makeText(this, "Title and Secret are required!", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                // Encrypt the data
                String encryptedData = EncryptionHelper.encrypt(secret);

                // 🔍 PROOF OF ENCRYPTION: Show the scrambled text!
                Toast.makeText(this, "Encrypting: " + encryptedData, Toast.LENGTH_LONG).show();

                // Save to file
                String filename = title + ".txt";
                java.io.FileOutputStream fos = openFileOutput(filename, Context.MODE_PRIVATE);
                fos.write(encryptedData.getBytes());
                fos.close();

                // Wait a tiny bit (optional) or just finish
                finish();

            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this, "Error saving file", Toast.LENGTH_SHORT).show();
            }
        });
    }
}