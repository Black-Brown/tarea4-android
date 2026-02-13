package com.example.tarea4;

import java.util.ArrayList;
import java.util.List;

/**
 * Proveedor de datos estáticos para la aplicación
 * Contiene listas de destinos turísticos, animales y frutas
 */
public class DataProvider {

    // Lista de destinos turísticos para ListView
    public static List<Item> getDestinosTuristicos() {
        List<Item> destinos = new ArrayList<>();
        destinos.add(new Item("París, Francia", android.R.drawable.ic_dialog_map));
        destinos.add(new Item("Roma, Italia", android.R.drawable.ic_dialog_info));
        destinos.add(new Item("Tokyo, Japón", android.R.drawable.ic_menu_compass));
        destinos.add(new Item("Nueva York, USA", android.R.drawable.ic_menu_mylocation));
        destinos.add(new Item("Barcelona, España", android.R.drawable.ic_menu_mapmode));
        destinos.add(new Item("Londres, Inglaterra", android.R.drawable.ic_dialog_map));
        destinos.add(new Item("Dubái, EAU", android.R.drawable.ic_menu_compass));
        destinos.add(new Item("Sydney, Australia", android.R.drawable.ic_menu_mylocation));
        return destinos;
    }

    // Lista de animales para GridView
    public static List<Item> getAnimales() {
        List<Item> animales = new ArrayList<>();
        animales.add(new Item("León", android.R.drawable.star_big_on));
        animales.add(new Item("Elefante", android.R.drawable.btn_star_big_on));
        animales.add(new Item("Tigre", android.R.drawable.star_big_on));
        animales.add(new Item("Jirafa", android.R.drawable.btn_star_big_on));
        animales.add(new Item("Oso", android.R.drawable.star_big_on));
        animales.add(new Item("Lobo", android.R.drawable.btn_star_big_on));
        animales.add(new Item("Águila", android.R.drawable.star_big_on));
        animales.add(new Item("Delfín", android.R.drawable.btn_star_big_on));
        return animales;
    }

    // Lista de frutas para GridView (categoría alternativa)
    public static List<Item> getFrutas() {
        List<Item> frutas = new ArrayList<>();
        frutas.add(new Item("Manzana", android.R.drawable.presence_online));
        frutas.add(new Item("Banana", android.R.drawable.presence_away));
        frutas.add(new Item("Naranja", android.R.drawable.presence_online));
        frutas.add(new Item("Uva", android.R.drawable.presence_away));
        frutas.add(new Item("Sandía", android.R.drawable.presence_online));
        frutas.add(new Item("Fresa", android.R.drawable.presence_away));
        frutas.add(new Item("Piña", android.R.drawable.presence_online));
        frutas.add(new Item("Mango", android.R.drawable.presence_away));
        return frutas;
    }

    // Categorías para el Spinner
    public static String[] getCategorias() {
        return new String[]{"Animales", "Frutas"};
    }
}
