package com.irvin.videojuegos_springapi;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class VideojuegoAdapter extends RecyclerView.Adapter<VideojuegoAdapter.ViewHolder> {
    private List<Videojuego> lista;

    private static final String BASE_URL_IMAGEN = "http://10.0.2.2:8080";

    public VideojuegoAdapter(List<Videojuego> lista) { this.lista = lista; }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_videojuego, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Videojuego v = lista.get(position);
        holder.titulo.setText(v.getTitulo());
        holder.descripcion.setText(v.getDescripcion());
        holder.categorias.setText("Categorías: " + (v.getCategorias() != null ? v.getCategorias() : "N/A"));

        String urlCompleta = BASE_URL_IMAGEN + v.getImagenUrl();

        Glide.with(holder.itemView.getContext())
                .load(urlCompleta)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.stat_notify_error)
                .into(holder.imagen);

        // Click en el botón para ver el video
        holder.btnVerDemo.setOnClickListener(view -> {
            String videoUrl = v.getVideoUrl();
            if (videoUrl != null && !videoUrl.isEmpty()) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(videoUrl));
                // Verificamos si hay una app que pueda manejar el intent (opcional pero recomendado)
                view.getContext().startActivity(intent);
            } else {
                Toast.makeText(view.getContext(), "No hay video disponible", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() { return lista.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView titulo, descripcion, categorias;
        ImageView imagen;
        Button btnVerDemo;

        public ViewHolder(View itemView) {
            super(itemView);
            titulo = itemView.findViewById(R.id.txtTitulo);
            descripcion = itemView.findViewById(R.id.txtDescripcion);
            categorias = itemView.findViewById(R.id.txtCategorias);
            imagen = itemView.findViewById(R.id.imgVideojuego);
            btnVerDemo = itemView.findViewById(R.id.btnVerDemo);
        }
    }
}
