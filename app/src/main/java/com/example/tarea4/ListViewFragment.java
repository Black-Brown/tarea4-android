package com.example.tarea4;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import java.util.List;

/**
 * Fragment que muestra una lista de destinos turísticos con imágenes
 * Utiliza ListView con un adaptador personalizado
 */
public class ListViewFragment extends Fragment {

    private ListView listView;
    private ListViewAdapter adapter;

    public ListViewFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_list_view, container, false);
        
        // Inicializar el ListView
        listView = view.findViewById(R.id.list_view);
        
        // Obtener los datos estáticos de destinos turísticos
        List<Item> destinos = DataProvider.getDestinosTuristicos();
        
        // Configurar el adaptador
        adapter = new ListViewAdapter(getContext(), destinos);
        listView.setAdapter(adapter);
        
        // Configurar el evento click en los items
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Item item = (Item) adapter.getItem(position);
                Toast.makeText(getContext(), "Seleccionaste: " + item.getNombre(), Toast.LENGTH_SHORT).show();
            }
        });
        
        return view;
    }
}
