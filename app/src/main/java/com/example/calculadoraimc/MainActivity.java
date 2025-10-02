package com.example.calculadoraimc;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    EditText editText_altura;
    EditText editText_peso;
    EditText editText_Nome;
    Button botao_Calcular;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        editText_altura = findViewById(R.id.editText_altura);
        editText_peso = findViewById(R.id.editText_peso);
        editText_Nome = findViewById(R.id.editTextName);
        botao_Calcular = findViewById(R.id.botao_Calcular);

       botao_Calcular.setOnClickListener(new View.OnClickListener(){

               public void onClick(View view) {
                   CalcularIMC();
               }

        });
    }

    public void CalcularIMC(){

        String alturaStr = editText_altura.getText().toString();
        String pesoStr = editText_peso.getText().toString();
        String nome = editText_Nome.getText().toString();
        float peso = Float.parseFloat(pesoStr);
        float altura = Float.parseFloat(alturaStr);

        float imc = peso / (altura * altura);


        Intent intent = new Intent(this, ResultActivity.class);
        Bundle bundle= new Bundle();
        bundle.putFloat("imc", imc);
        bundle.putFloat("peso", peso);
        bundle.putFloat("altura", altura);
        bundle.putString("nome", nome);
        intent.putExtras(bundle);
        startActivity(intent);

    }


}