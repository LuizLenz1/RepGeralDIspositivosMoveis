package com.example.doisfragmentos;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentB extends Fragment {

    private static final String ARG_DATA = "data_key";

    // 1. Método "fábrica" para criar o fragmento com argumentos
    public static FragmentB newInstance(String data) {
        FragmentB fragment = new FragmentB();
        Bundle args = new Bundle();
        args.putString(ARG_DATA, data);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_b, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView textViewMensagem = view.findViewById(R.id.textViewMensagemRecebida);

        // 2. Pega os argumentos e exibe o dado
        if (getArguments() != null) {
            String dataRecebida = getArguments().getString(ARG_DATA);
            textViewMensagem.setText(dataRecebida);
        }
    }
}