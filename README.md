# Tarea 4 - Aplicación Android

## Descripción
Aplicación Android que demuestra el uso de diferentes componentes de interfaz gráfica.

## Componentes Implementados

### 1. ListView con Imágenes
- Muestra una lista de destinos turísticos
- Cada item tiene una imagen y texto
- Click en items muestra un Toast

### 2. GridView
- Cuadrícula de 2 columnas
- Muestra animales con imágenes
- Click en items muestra un Toast

### 3. Tabs (TabLayout + ViewPager2)
- Navegación entre 3 fragmentos:
  - ListView
  - GridView
  - Input (Spinner + EditText + TextView)

### 4. Spinner
- Selector de categorías (Animales/Frutas)
- Actualiza el TextView dinámicamente

### 5. EditText y TextView
- Campo de texto para búsqueda
- TextView muestra resultados en tiempo real

## Características Técnicas
- **Sin base de datos**: Todos los datos son estáticos
- **Datos**: Proveídos por la clase `DataProvider`
- **Imágenes**: Uso de iconos del sistema Android
- **Arquitectura**: Fragments con ViewPager2

## Estructura del Código

### Clases Principales
- `MainActivity`: Actividad principal con TabLayout
- `ViewPagerAdapter`: Adaptador para ViewPager2
- `ListViewFragment`: Fragment con ListView
- `GridViewFragment`: Fragment con GridView
- `InputFragment`: Fragment con Spinner, EditText y TextView

### Adaptadores
- `ListViewAdapter`: Adaptador personalizado para ListView
- `GridViewAdapter`: Adaptador personalizado para GridView

### Modelo y Datos
- `Item`: Modelo de datos (nombre + imagen)
- `DataProvider`: Proveedor de datos estáticos

## Requisitos
- Android Studio Arctic Fox o superior
- Min SDK: 24 (Android 7.0)
- Target SDK: 36
- Java 11

## Instalación
1. Abrir el proyecto en Android Studio
2. Sincronizar Gradle
3. Ejecutar en emulador o dispositivo físico

## Autor
Tarea 4 - Desarrollo de Aplicaciones Móviles
