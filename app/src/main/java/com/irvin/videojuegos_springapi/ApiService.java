package com.irvin.videojuegos_springapi;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    @GET("api/mostrar-videojuegos")
    Call<List<Videojuego>> obtenerVideojuegos();
}
