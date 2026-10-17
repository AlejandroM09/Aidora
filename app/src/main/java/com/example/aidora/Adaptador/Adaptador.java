package com.example.aidora.Adaptador;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.aidora.Modelo.Publicacion;
import com.example.aidora.R;

import java.util.ArrayList;
import java.util.List;

public class Adaptador extends RecyclerView.Adapter<Adaptador.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(Publicacion publicacion);
    }

    private final List<Publicacion> publicaciones = new ArrayList<>();
    private OnItemClickListener listener;

    public Adaptador(List<Publicacion> publicaciones) {
        this.publicaciones.addAll(publicaciones);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void actualizar(List<Publicacion> nuevaLista) {
        publicaciones.clear();
        publicaciones.addAll(nuevaLista);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_publicacion, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {
        Publicacion p = publicaciones.get(position);
        h.txtNombre.setText(p.getNombre());
        h.txtRS.setText("RS: " + p.getRs());
        h.txtEstado.setText(p.getEstado());
        h.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(p);
        });
    }

    @Override
    public int getItemCount() {
        return publicaciones.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView txtNombre, txtRS, txtEstado;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombre = itemView.findViewById(R.id.txtNombre);
            txtRS = itemView.findViewById(R.id.txtRS);
            txtEstado = itemView.findViewById(R.id.txtEstado);
        }
    }
}