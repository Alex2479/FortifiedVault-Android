# 🛡️ FortifiedVault - Android Security App

A secure, offline password manager built for Android. This application demonstrates the implementation of military-grade encryption, secure storage, and biometric authentication.

## 🚀 Key Features

* **Biometric Authentication:** Uses `AndroidX Biometric` to lock the app behind the device's hardware fingerprint/face sensor.
* **AES-256 Encryption:** All data is encrypted in real-time using a custom AES engine before being saved.
* **Privacy Mode:** Implements `FLAG_SECURE` to prevent the Android OS from taking screenshots or screen recordings of sensitive views.
* **Sandboxed Storage:** Uses Android Internal Storage to isolate encrypted files from other apps.
* **Clipboard Security:** Includes secure "Copy to Clipboard" functionality for easy password usage.

## 🛠️ Tech Stack

* **Language:** Java
* **Architecture:** MVC
* **Security:** `javax.crypto` (AES/CBC/PKCS5Padding), `androidx.biometric`
* **UI Components:** RecyclerView, CardView, ConstraintLayout

## 📸 Screenshots
*(You can upload your screenshots here later!)*

## 🔒 How it Works (The "Digital Shredder")

1.  **Input:** User enters a secret (e.g., "MyPassword123").
2.  **Encryption:** The app generates a unique key and scrambles the text into a cipher string (e.g., `8d7s6f87g...`).
3.  **Storage:** Only the cipher string is written to the device's storage.
4.  **Decryption:** When authorized via fingerprint, the app reads the cipher string and reverses the process to display the original text.
