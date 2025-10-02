package com.example.calculadoraimc;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import android.widget.TextView;
import android.widget.ImageView;

import org.w3c.dom.Text;

import java.util.Locale;


public class ResultActivity extends AppCompatActivity {

    TextView textView_Altura;
    TextView textView_Peso;
    TextView textView_IMC;
    TextView textView_Nome;
    ImageView imageView_result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);

        textView_Altura = findViewById(R.id.textView_Altura);
        textView_Peso = findViewById(R.id.textView_peso);
        textView_IMC = findViewById(R.id.textView_IMC);
        textView_Nome = findViewById(R.id.TextView_Nome);
        imageView_result = findViewById(R.id.imageView_result);


        Bundle bundle = getIntent().getExtras();


        if (bundle != null) {
            float imc = bundle.getFloat("imc");
            float peso = bundle.getFloat("peso");
            float altura = bundle.getFloat("altura");
            String nome = bundle.getString("nome");


            exibirResultado(imc,peso,altura, nome);

        }

    }

    public void exibirResultado(float imc, float peso, float altura, String nome){

        String alturaStr= String.format(Locale.getDefault(), " Altura: %.2f m", altura);
        textView_Altura.setText(alturaStr);
        String pesoStr= String.format(Locale.getDefault(), " Peso: %.1f kg", peso);
        textView_Peso.setText(pesoStr);
        String IMCStr = String.format(Locale.getDefault(), " IMC:   %.2f  ", imc);
        textView_IMC.setText(IMCStr);
        textView_Nome.setText(nome);

        int imagemViewResult;

        if (imc < 18.5) {
            imagemViewResult = R.drawable.abaixopeso;
        } else if (imc < 24.9) {
            imagemViewResult = R.drawable.normal;

        } else if (imc < 29.9) {
            imagemViewResult = R.drawable.sobrepeso;

        } else if (imc < 34.9) {
            imagemViewResult = R.drawable.obesidade1;

        } else if (imc < 39.9) {
            imagemViewResult = R.drawable.obesidade2;

        } else {
            imagemViewResult = R.drawable.obesidade3;
        }

        imageView_result.setImageResource(imagemViewResult);

    }


}