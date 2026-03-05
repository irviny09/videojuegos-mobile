package com.irvin.videojuegos_springapi;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        RecyclerView rv = findViewById(R.id.rvVideojuegos);
        rv.setLayoutManager(new LinearLayoutManager(this));
        List<Videojuego> listaPrueba = new ArrayList<>();
        VideojuegoAdapter adapter = new VideojuegoAdapter(listaPrueba);
        rv.setAdapter(adapter);

    }
}