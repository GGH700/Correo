package com.example.correo;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etPara;
    private EditText etAsunto;
    private EditText etMensaje;
    private Button btnAceptar;
    private Button btnCancelar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPara = findViewById(R.id.editTextTextEmailAddress2);
        etAsunto = findViewById(R.id.editTextText);
        etMensaje = findViewById(R.id.editTextTextMultiLine);
        btnAceptar = findViewById(R.id.button);
        btnCancelar = findViewById(R.id.button2);

        btnAceptar.setOnClickListener(v -> {
            String para = etPara.getText().toString().trim();
            String asunto = etAsunto.getText().toString().trim();
            String mensaje = etMensaje.getText().toString().trim();

            if (para.isEmpty()) {
                etPara.setError("Ingresa un destinatario");
                etPara.requestFocus();
                return;
            }

            Intent intentCorreo = new Intent(Intent.ACTION_SENDTO);
            intentCorreo.setData(Uri.parse("mailto:" + Uri.encode(para)));
            intentCorreo.putExtra(Intent.EXTRA_SUBJECT, asunto);
            intentCorreo.putExtra(Intent.EXTRA_TEXT, mensaje);

            startActivity(Intent.createChooser(intentCorreo, "Enviar correo con..."));
        });

        btnCancelar.setOnClickListener(v -> {

            etPara.setText("");
            etAsunto.setText("");
            etMensaje.setText("");
            Toast.makeText(this, "Campos limpiados", Toast.LENGTH_SHORT).show();
        });
    }
}