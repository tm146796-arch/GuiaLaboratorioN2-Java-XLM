package com.example.cordero.anyi;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private EditText etNota1, etPeso1, etNota2, etPeso2;
    private EditText etNota3, etPeso3, etNota4, etPeso4;
    private TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNota1 = findViewById(R.id.etNota1);
        etPeso1 = findViewById(R.id.etPeso1);
        etNota2 = findViewById(R.id.etNota2);
        etPeso2 = findViewById(R.id.etPeso2);
        etNota3 = findViewById(R.id.etNota3);
        etPeso3 = findViewById(R.id.etPeso3);
        etNota4 = findViewById(R.id.etNota4);
        etPeso4 = findViewById(R.id.etPeso4);
        tvResultado = findViewById(R.id.tvResultado);

        findViewById(R.id.btnCalcular).setOnClickListener(v -> {
            ocultarTeclado(v);
            calcular();
        });

        findViewById(R.id.btnLimpiar).setOnClickListener(v -> {
            ocultarTeclado(v);
            limpiar();
        });
    }

    private void calcular() {
        if (campoVacio(etNota1) || campoVacio(etPeso1)
                || campoVacio(etNota2) || campoVacio(etPeso2)
                || campoVacio(etNota3) || campoVacio(etPeso3)
                || campoVacio(etNota4) || campoVacio(etPeso4)) {
            Toast.makeText(this, R.string.error_complete_all, Toast.LENGTH_SHORT).show();
            return;
        }

        Double n1 = leer(etNota1), p1 = leer(etPeso1);
        Double n2 = leer(etNota2), p2 = leer(etPeso2);
        Double n3 = leer(etNota3), p3 = leer(etPeso3);
        Double n4 = leer(etNota4), p4 = leer(etPeso4);

        if (n1 == null || p1 == null || n2 == null || p2 == null
                || n3 == null || p3 == null || n4 == null || p4 == null) {
            Toast.makeText(this, R.string.error_invalid_number, Toast.LENGTH_SHORT).show();
            return;
        }

        if (!notaValida(n1) || !notaValida(n2) || !notaValida(n3) || !notaValida(n4)) {
            Toast.makeText(this, R.string.error_grade_range, Toast.LENGTH_SHORT).show();
            return;
        }

        if (!pesoValido(p1) || !pesoValido(p2) || !pesoValido(p3) || !pesoValido(p4)) {
            Toast.makeText(this, R.string.error_weight_range, Toast.LENGTH_SHORT).show();
            return;
        }

        double sumaPesos = p1 + p2 + p3 + p4;
        if (Math.abs(sumaPesos - 100.0) > 0.0001) {
            Toast.makeText(this, R.string.error_weight_sum, Toast.LENGTH_SHORT).show();
            return;
        }

        double promedio = (n1 * p1 + n2 * p2 + n3 * p3 + n4 * p4) / 100.0;
        String estado = promedio >= 11 ? getString(R.string.status_approved)
                : getString(R.string.status_in_progress);

        tvResultado.setText(String.format(
                Locale.getDefault(),
                getString(R.string.result_format),
                promedio,
                estado
        ));
    }

    private boolean campoVacio(EditText et) {
        if (et.getText().toString().trim().isEmpty()) {
            et.setError(getString(R.string.error_required_field));
            et.requestFocus();
            return true;
        }
        return false;
    }

    private Double leer(EditText et) {
        String texto = et.getText().toString().trim().replace(",", ".");
        try {
            return Double.parseDouble(texto);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private boolean notaValida(double nota) {
        return nota >= 0 && nota <= 20;
    }

    private boolean pesoValido(double peso) {
        return peso >= 0 && peso <= 100;
    }

    private void limpiar() {
        etNota1.setText("");
        etPeso1.setText("");
        etNota2.setText("");
        etPeso2.setText("");
        etNota3.setText("");
        etPeso3.setText("");
        etNota4.setText("");
        etPeso4.setText("");
        tvResultado.setText(R.string.result_empty);
        etNota1.requestFocus();
    }

    private void ocultarTeclado(View view) {
        InputMethodManager imm =
                (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}
