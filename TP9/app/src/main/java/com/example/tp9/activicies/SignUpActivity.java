package com.example.tp9.activicies;
import com.example.tp9.R;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class SignUpActivity extends AppCompatActivity {

    EditText etNom, etAge, etEmail, etPassword;
    Button btnValider;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        etNom = findViewById(R.id.etNom);
        etAge = findViewById(R.id.etAge);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnValider = findViewById(R.id.btnValider);

        db = new DatabaseHelper(this);

        // TextWatcher pour validation dynamique
        TextWatcher watcher = new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            public void afterTextChanged(Editable s) {
                btnValider.setEnabled(verifierFormulaire());
            }
        };

        etNom.addTextChangedListener(watcher);
        etAge.addTextChangedListener(watcher);
        etEmail.addTextChangedListener(watcher);
        etPassword.addTextChangedListener(watcher);

        btnValider.setOnClickListener(v -> validerFormulaire());
    }

    // Vérifier les champs
    private boolean verifierFormulaire() {
        try {
            String nom = etNom.getText().toString();
            String ageStr = etAge.getText().toString();
            String email = etEmail.getText().toString();
            String pass = etPassword.getText().toString();

            if (nom.isEmpty() || ageStr.isEmpty() || email.isEmpty() || pass.isEmpty())
                return false;

            int age = Integer.parseInt(ageStr);
            if (age < 0 || age > 120)
                return false;

            if (!email.contains("@"))
                return false;

            if (pass.length() < 6)
                return false;

            return true;

        } catch (Exception e) {
            return false; // éviter crash
        }
    }

    // Enregistrer utilisateur
    private void validerFormulaire() {
        try {
            String nom = etNom.getText().toString();
            int age = Integer.parseInt(etAge.getText().toString());
            String email = etEmail.getText().toString();
            String pass = etPassword.getText().toString();

            db.insertUser(nom, age, email, pass);

            Toast.makeText(this, "Inscription réussie", Toast.LENGTH_SHORT).show();
            finish();

        } catch (Exception e) {
            Toast.makeText(this, "Erreur de saisie", Toast.LENGTH_SHORT).show();
        }
    }
}
