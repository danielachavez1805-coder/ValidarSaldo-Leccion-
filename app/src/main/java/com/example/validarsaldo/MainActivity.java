package com.example.validarsaldo;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity extends AppCompatActivity {

    EditText txtSaldo;
    TextView txtEstado;
    Button btnGrabar;

    DatabaseReference referencia;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtSaldo = findViewById(R.id.txtSaldo);
        txtEstado = findViewById(R.id.txtEstado);
        btnGrabar = findViewById(R.id.btnGrabar);

        referencia = FirebaseDatabase.getInstance().getReference("Saldo");

        btnGrabar.setOnClickListener(view -> {

            String valor = txtSaldo.getText().toString();

            if(valor.isEmpty()){
                Toast.makeText(MainActivity.this,"Ingrese un saldo",Toast.LENGTH_SHORT).show();
                return;
            }

            double saldo = Double.parseDouble(valor);

            String estado;

            if(saldo == 0){
                estado = "Inactiva";
            }else{
                estado = "Activa";
            }

            txtEstado.setText(estado);

            referencia.setValue(estado)
                    .addOnSuccessListener(unused ->
                            Toast.makeText(MainActivity.this,"Guardado correctamente",Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e ->
                            Toast.makeText(MainActivity.this,"Error al guardar",Toast.LENGTH_SHORT).show());

        });

    }
}