package com.example.doisfragmentos;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

// 1. Implementar a interface do Fragmento A
public class MainActivity extends AppCompatActivity implements FragmentA.OnDataSendListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Carregar o Fragmento A inicialmente
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .add(R.id.fragment_container, new FragmentA())
                    .commit();
        }
    }

    // 3. Este método é chamado pelo Fragmento A quando o botão é clicado
    @Override
    public void onDataSend(String data) {
        // 4. Cria o Fragmento B usando o método newInstance
        FragmentB fragmentB = FragmentB.newInstance(data);

        // 5. Realiza a transação para trocar o Fragmento A pelo B
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragmentB)
                .addToBackStack(null) // Permite voltar ao Fragmento A com o botão "voltar"
                .commit();
    }
}