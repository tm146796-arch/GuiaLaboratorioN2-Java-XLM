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
    private EditText etEquipo, etWatts, etHoras, etDias, etTarifa, etDescuento;
    private TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etEquipo = findViewById(R.id.etEquipo);
        etWatts = findViewById(R.id.etWatts);
        etHoras = findViewById(R.id.etHoras);
        etDias = findViewById(R.id.etDias);
        etTarifa = findViewById(R.id.etTarifa);
        etDescuento = findViewById(R.id.etDescuento);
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
        String equipo = etEquipo.getText().toString().trim();

        if (equipo.isEmpty()) {
            String mensaje = getString(R.string.error_equipment_required);
            etEquipo.setError(mensaje);
            Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
            return;
        }

        if (campoVacio(etWatts) || campoVacio(etHoras)
                || campoVacio(etDias) || campoVacio(etTarifa)) {
            Toast.makeText(this, R.string.error_complete_required, Toast.LENGTH_SHORT).show();
            return;
        }

        Double watts = leer(etWatts);
        Double horas = leer(etHoras);
        Double dias = leer(etDias);
        Double tarifa = leer(etTarifa);
        Double descuento = leerDescuento();

        if (watts == null || horas == null || dias == null
                || tarifa == null || descuento == null) {
            Toast.makeText(this, R.string.error_invalid_number, Toast.LENGTH_SHORT).show();
            return;
        }

        if (watts <= 0) {
            Toast.makeText(this, R.string.error_watts_range, Toast.LENGTH_SHORT).show();
            return;
        }

        if (horas <= 0 || horas > 24) {
            Toast.makeText(this, R.string.error_hours_range, Toast.LENGTH_SHORT).show();
            return;
        }

        if (dias < 1 || dias > 31) {
            Toast.makeText(this, R.string.error_days_range, Toast.LENGTH_SHORT).show();
            return;
        }

        if (tarifa <= 0) {
            Toast.makeText(this, R.string.error_rate_range, Toast.LENGTH_SHORT).show();
            return;
        }

        if (descuento < 0 || descuento > 100) {
            Toast.makeText(this, R.string.error_discount_range, Toast.LENGTH_SHORT).show();
            return;
        }

        double kw = watts / 1000.0;
        double kwhMes = kw * horas * dias;
        double costoBase = kwhMes * tarifa;
        double costoFinal = costoBase - (costoBase * descuento / 100.0);

        tvResultado.setText(String.format(
                Locale.getDefault(),
                getString(R.string.result_format),
                equipo,
                watts,
                kwhMes,
                costoBase,
                costoFinal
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

    private Double leerDescuento() {
        String texto = etDescuento.getText().toString().trim();
        if (texto.isEmpty()) {
            return 0.0;
        }
        return leer(etDescuento);
    }

    private void limpiar() {
        etEquipo.setText("");
        etWatts.setText("");
        etHoras.setText("");
        etDias.setText("");
        etTarifa.setText("");
        etDescuento.setText("");
        tvResultado.setText(R.string.result_empty);
        etEquipo.requestFocus();
    }

    private void ocultarTeclado(View view) {
        InputMethodManager imm =
                (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}
