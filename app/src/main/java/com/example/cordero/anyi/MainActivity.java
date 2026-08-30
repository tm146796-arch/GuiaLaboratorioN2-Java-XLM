package com.example.cordero.anyi;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private EditText etTemperatura;
    private Spinner spConversion;
    private TextView tvResultado;

    @SuppressLint("ClickableViewAccessibility")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etTemperatura = findViewById(R.id.etTemperatura);
        spConversion = findViewById(R.id.spConversion);
        tvResultado = findViewById(R.id.tvResultado);

        String[] opciones = {
                getString(R.string.conversion_celsius_to_fahrenheit),
                getString(R.string.conversion_fahrenheit_to_celsius)
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                opciones
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spConversion.setAdapter(adapter);

        spConversion.setOnTouchListener((v, event) -> {
            ocultarTeclado(v);
            return false;
        });

        findViewById(R.id.btnConvertir).setOnClickListener(v -> {
            ocultarTeclado(v);
            convertir();
        });
        findViewById(R.id.btnLimpiar).setOnClickListener(v -> {
            ocultarTeclado(v);
            limpiar();
        });
    }

    private void convertir() {
        String texto = etTemperatura.getText().toString().trim().replace(",", ".");

        if (texto.isEmpty()) {
            String mensaje = getString(R.string.error_empty_temperature);
            etTemperatura.setError(mensaje);
            Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
            return;
        }

        double valor;
        try {
            valor = Double.parseDouble(texto);
        } catch (NumberFormatException e) {
            Toast.makeText(this, R.string.error_invalid_number, Toast.LENGTH_SHORT).show();
            return;
        }

        double resultado;
        String unidad;

        if (spConversion.getSelectedItemPosition() == 0) {
            resultado = (valor * 9 / 5) + 32;
            unidad = "°F";
        } else if (spConversion.getSelectedItemPosition() == 1) {
            resultado = (valor - 32) * 5 / 9;
            unidad = "°C";
        } else {
            Toast.makeText(this, R.string.error_invalid_conversion, Toast.LENGTH_SHORT).show();
            return;
        }

        tvResultado.setText(String.format(
                Locale.getDefault(),
                getString(R.string.result_format),
                resultado,
                unidad
        ));
    }

    private void limpiar() {
        etTemperatura.setText("");
        tvResultado.setText(R.string.result_empty);
        etTemperatura.requestFocus();
    }

    private void ocultarTeclado(View view) {
        InputMethodManager imm =
                (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}
