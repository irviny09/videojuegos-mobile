package com.irvin.videojuegos_springapi;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.irvin.videojuegos_springapi.R;
import com.irvin.videojuegos_springapi.Videojuego;

import java.time.Instant;
import java.util.List;

public class VideojuegoAdapter extends RecyclerView.Adapter<VideojuegoAdapter.ViewHolder> {
    private List<Videojuego> lista;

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
        // holder.txtCategorias.setText("Categorías: " + v.getCategorias());

        //Glide.with(holder.itemView.getContext())
         //       .load(v.getImagenUrl())
          //      .placeholder(R.drawable.ic_launcher_background) // Imagen mientras carga
            //    .into(holder.imagen);
    }

    @Override
    public int getItemCount() { return lista.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView titulo, descripcion;
        ImageView imagen;
        public ViewHolder(View itemView) {
            super(itemView);
            titulo = itemView.findViewById(R.id.txtTitulo);
            descripcion = itemView.findViewById(R.id.txtDescripcion);
            imagen = itemView.findViewById(R.id.imgVideojuego);
        }
    }
}