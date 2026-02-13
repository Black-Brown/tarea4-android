package com.example.tarea4;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.Toast;

import java.util.List;

/**
 * Fragment que muestra una cuadrícula de animales con imágenes
 * Utiliza GridView con un adaptador personalizado
 */
public class GridViewFragment extends Fragment {

    private GridView gridView;
    private GridViewAdapter adapter;

    public GridViewFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_grid_view, container, false);
        
        // Inicializar el GridView
        gridView = view.findViewById(R.id.grid_view);
        
        // Obtener los datos estáticos de animales
        List<Item> animales = DataProvider.getAnimales();
        
        // Configurar el adaptador
        adapter = new GridViewAdapter(getContext(), animales);
        gridView.setAdapter(adapter);
        
        // Configurar el evento click en los items
        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Item item = (Item) adapter.getItem(position);
                Toast.makeText(getContext(), "Seleccionaste: " + item.getNombre(), Toast.LENGTH_SHORT).show();
            }
        });
        
        return view;
    }
}
