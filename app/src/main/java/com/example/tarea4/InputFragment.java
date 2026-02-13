package com.example.tarea4;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

/**
 * Fragment que demuestra el uso de Spinner, EditText y TextView
 * El Spinner permite seleccionar categorías y el EditText filtra contenido
 */
public class InputFragment extends Fragment {

    private Spinner spinner;
    private EditText editText;
    private TextView textView;
    private String categoriaSeleccionada = "";

    public InputFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_input, container, false);
        
        // Inicializar vistas
        spinner = view.findViewById(R.id.spinner);
        editText = view.findViewById(R.id.edit_text);
        textView = view.findViewById(R.id.text_view);
        
        // Configurar el Spinner con categorías
        String[] categorias = DataProvider.getCategorias();
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
            getContext(),
            android.R.layout.simple_spinner_item,
            categorias
        );
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(spinnerAdapter);
        
        // Listener para el Spinner
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                categoriaSeleccionada = categorias[position];
                actualizarTexto();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                categoriaSeleccionada = "";
            }
        });
        
        // Listener para el EditText
        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                actualizarTexto();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
        
        return view;
    }
    
    /**
     * Actualiza el TextView con la información de la categoría seleccionada
     * y el texto ingresado
     */
    private void actualizarTexto() {
        String textoIngresado = editText.getText().toString().trim();
        
        if (categoriaSeleccionada.isEmpty() && textoIngresado.isEmpty()) {
            textView.setText("Selecciona una categoría y escribe algo...");
        } else if (categoriaSeleccionada.isEmpty()) {
            textView.setText("Selecciona una categoría del Spinner");
        } else if (textoIngresado.isEmpty()) {
            textView.setText("Categoría seleccionada: " + categoriaSeleccionada + "\n\nEscribe algo en el campo de texto para buscar...");
        } else {
            // Mostrar información combinada
            String resultado = "📋 Categoría: " + categoriaSeleccionada + "\n\n" +
                             "🔍 Buscando: " + textoIngresado + "\n\n";
            
            if (categoriaSeleccionada.equals("Animales")) {
                resultado += "💡 Sugerencia: Intenta buscar 'león', 'tigre', 'elefante', etc.";
            } else if (categoriaSeleccionada.equals("Frutas")) {
                resultado += "💡 Sugerencia: Intenta buscar 'manzana', 'banana', 'naranja', etc.";
            }
            
            textView.setText(resultado);
        }
    }
}
