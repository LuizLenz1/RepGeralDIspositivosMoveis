package com.example.doisfragmentos;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentA extends Fragment {

    // 1. Definir a interface de comunicação
    public interface OnDataSendListener {
        void onDataSend(String data);
    }

    private OnDataSendListener listener;
    private EditText editTextMensagem;
    private Button buttonEnviar;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        // 2. Garantir que a Activity implementa a interface
        if (context instanceof OnDataSendListener) {
            listener = (OnDataSendListener) context;
        } else {
            throw new ClassCastException(context.toString()
                    + " deve implementar OnDataSendListener");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_a, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        editTextMensagem = view.findViewById(R.id.editTextMensagem);
        buttonEnviar = view.findViewById(R.id.buttonEnviar);

        buttonEnviar.setOnClickListener(v -> {
            String mensagem = editTextMensagem.getText().toString();
            // 3. Chamar o método da interface para enviar o dado para a Activity
            listener.onDataSend(mensagem);
        });
    }
}