package com.irvin.videojuegos_springapi;

import com.google.gson.annotations.SerializedName;

public class Videojuego {
    @SerializedName("VideojuegosId")
    private int id;

    @SerializedName("Videojuegos_Titulo")
    private String titulo;

    @SerializedName("Videojuegos_Descripcion")
    private String descripcion;

    @SerializedName("Multimedia_ImagenURL")
    private String imagenUrl;

    @SerializedName("Multimedia_DemoURL")
    private String videoUrl;

    @SerializedName("categorias")
    private String categorias;

    // Getters
    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public String getImagenUrl() { return imagenUrl; }
    public String getVideoUrl() { return videoUrl; }
    public String getCategorias() { return categorias; }
}
