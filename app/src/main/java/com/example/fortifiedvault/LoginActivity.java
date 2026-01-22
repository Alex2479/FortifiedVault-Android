package com.example.fortifiedvault;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;
import java.util.concurrent.Executor;

public class LoginActivity extends AppCompatActivity {

    // Declare the variables
    private Executor executor;
    private BiometricPrompt biometricPrompt;
    private BiometricPrompt.PromptInfo promptInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // 1. Setup the "Executor"
        // This tells Android to run the biometric check on the main UI thread
        executor = ContextCompat.getMainExecutor(this);

        // 2. Define what happens during the scan (The Callback)
        biometricPrompt = new BiometricPrompt(LoginActivity.this, executor, new BiometricPrompt.AuthenticationCallback() {
            @Override
            public void onAuthenticationError(int errorCode, @NonNull CharSequence errString) {
                super.onAuthenticationError(errorCode, errString);
                // Handle error (e.g., user clicked cancel, or too many failed attempts)
                Toast.makeText(getApplicationContext(), "Authentication error: " + errString, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onAuthenticationSucceeded(@NonNull BiometricPrompt.AuthenticationResult result) {
                super.onAuthenticationSucceeded(result);
                // SUCCESS! The fingerprint matched.
                Toast.makeText(getApplicationContext(), "Access Granted!", Toast.LENGTH_SHORT).show();

                // MOVE TO THE NEXT SCREEN (The Vault Floor)
                Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                startActivity(intent);
                finish(); // Prevents user from going back to login with the back button
            }

            @Override
            public void onAuthenticationFailed() {
                super.onAuthenticationFailed();
                // Fingerprint read, but didn't match.
                Toast.makeText(getApplicationContext(), "Authentication failed. Try again.", Toast.LENGTH_SHORT).show();
            }
        });

        // 3. Configure the pop-up dialog box
        promptInfo = new BiometricPrompt.PromptInfo.Builder()
                .setTitle("Unlock Fortified Vault")
                .setSubtitle("Confirm your identity to access secured notes")
                .setNegativeButtonText("Use Password Instead") // Mandatory button
                .build();

        // 4. Hook it up to your button
        Button loginButton = findViewById(R.id.btnLogin); // Make sure this ID matches your XML
        loginButton.setOnClickListener(view -> {
            biometricPrompt.authenticate(promptInfo);
        });
    }
}
