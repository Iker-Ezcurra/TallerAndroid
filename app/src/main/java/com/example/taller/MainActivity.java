package com.example.taller;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText etMatricula, etMarca, etModelo, etKm, etBastidor;
    TextView tvResultado;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etMatricula = findViewById(R.id.etMatricula);
        etMarca = findViewById(R.id.etMarca);
        etModelo = findViewById(R.id.etModelo);
        etKm = findViewById(R.id.etKm);
        etBastidor = findViewById(R.id.etBastidor);
        tvResultado = findViewById(R.id.tvResultado);

        db = new DBHelper(this);
    }

    public void insertarCoche(View view) {
        try {
            Coche coche = new Coche(
                    etMatricula.getText().toString(),
                    etMarca.getText().toString(),
                    etModelo.getText().toString(),
                    Integer.parseInt(etKm.getText().toString()),
                    etBastidor.getText().toString()
            );

            boolean insertado = db.insertarCoche(coche);

            if (insertado) {
                Toast.makeText(this, "Coche insertado", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Error: matrícula duplicada", Toast.LENGTH_SHORT).show();
            }

        } catch (Exception e) {
            Toast.makeText(this, "Datos incorrectos", Toast.LENGTH_SHORT).show();
        }
    }

    public void eliminarCoche(View view) {
        int filas = db.borrarCoche(etMatricula.getText().toString());

        if (filas > 0) {
            Toast.makeText(this, "Coche borrado", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Coche no encontrado", Toast.LENGTH_SHORT).show();
        }
    }

    public void mostrarCoches(View view) {
        ArrayList<Coche> lista = db.obtenerCoches();
        String resultado = "";

        for (Coche c : lista) {
            resultado += c.toString();
        }

        tvResultado.setText(resultado);
    }
}