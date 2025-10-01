package com.example.sorteiorandow;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.TextView;
import android.widget.Button;
import android.widget.EditText;
import java.util.Random;


public class MainActivity extends AppCompatActivity {

    Button botaoSortear;
    EditText valorMin;
    EditText valorMax;
    TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        botaoSortear = findViewById(R.id.button_Sortear);
        valorMin = findViewById(R.id.editText_valorMin);
        valorMax = findViewById(R.id.editText_valorMax);
        resultado = findViewById(R.id.Resultado);


        botaoSortear.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v){

                int vMax = Integer.parseInt(valorMax.getText().toString());
                int vMin = Integer.parseInt(valorMin.getText().toString());

                Random random = new Random();

                int result = random.nextInt(vMax - vMin + 1) + vMin;

                resultado.setText(String.valueOf(result));
            }
        });


    }

    }

