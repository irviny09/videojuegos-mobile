package com.irvin.videojuegos_springapi;

public class Videojuego {
    private int VideojuegosId;
    private String Videojuegos_Titulo;
    private String Videojuegos_Descripcion;
    private String Multimedia_ImagenURL;
    private String categorias;

    // Constructor vacío (necesario para las librerías de JSON)
    public Videojuego() {}

    // Getters (para que el Adapter pueda leer los datos)
    public int getVideojuegosId() { return VideojuegosId; }
    public String getTitulo() { return Videojuegos_Titulo; }
    public String getDescripcion() { return Videojuegos_Descripcion; }
    public String getImagenUrl() { return Multimedia_ImagenURL; }
    public String getCategorias() { return categorias; }

    public void setVideojuegos_Titulo(String titulo) { this.Videojuegos_Titulo = titulo; }
}
