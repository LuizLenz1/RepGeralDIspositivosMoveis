package com.example.doisfragmentos_remake;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link fragment_input#newInstance} factory method to
 * create an instance of this fragment.
 */
public class fragment_input extends Fragment {
    EditText etPeso, etAltura;
    Button btnCalcular;


    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public fragment_input() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment fragment_input.
     */
    // TODO: Rename and change types and number of parameters
    public static fragment_input newInstance(String param1, String param2) {
        fragment_input fragment = new fragment_input();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_input, container, false);

        etPeso = view.findViewById(R.id.et_Peso);
        etAltura = view.findViewById(R.id.et_Altura);
        btnCalcular = view.findViewById(R.id.btn_Resultado);

        btnCalcular.setOnClickListener(v -> {

            double peso = Double.parseDouble(etPeso.getText().toString());
            double altura = Double.parseDouble(etAltura.getText().toString());
            double imc = peso / (altura * altura);

            Bundle pacote = new Bundle();
            pacote.putDouble("valor_imc", imc);

            fragmentResullt fragmentB =  new fragmentResullt();
            fragmentB.setArguments(pacote); // Entrega o pacote pro Fragmento B

            // troca na tela
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.container_principal, fragmentB)
                    .addToBackStack(null)
                    .commit();
        });

        return view;
    }
}