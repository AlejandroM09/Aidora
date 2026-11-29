package com.example.aidora.Adaptador;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.example.aidora.Modelo.Publicacion;
import com.example.aidora.R;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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
        final List<Publicacion> anterior = new ArrayList<>(publicaciones);
        DiffUtil.DiffResult diff = DiffUtil.calculateDiff(new DiffUtil.Callback() {
            @Override
            public int getOldListSize() {
                return anterior.size();
            }

            @Override
            public int getNewListSize() {
                return nuevaLista.size();
            }

            @Override
            public boolean areItemsTheSame(int viejo, int nuevo) {
                return anterior.get(viejo).getIdPublicacion() == nuevaLista.get(nuevo).getIdPublicacion();
            }

            @Override
            public boolean areContentsTheSame(int viejo, int nuevo) {
                Publicacion a = anterior.get(viejo);
                Publicacion b = nuevaLista.get(nuevo);
                return Objects.equals(a.getNombre(), b.getNombre())
                        && Objects.equals(a.getRs(), b.getRs())
                        && Objects.equals(a.getEstado(), b.getEstado());
            }
        });
        publicaciones.clear();
        publicaciones.addAll(nuevaLista);
        diff.dispatchUpdatesTo(this);
    }



    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_publicacion, parent, false);
        final ViewHolder holder = new ViewHolder(v);
        v.setOnClickListener(view -> {
            int posicion = holder.getBindingAdapterPosition();
            if (posicion != RecyclerView.NO_POSITION && listener != null) {
                listener.onItemClick(publicaciones.get(posicion));
            }
        });
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {
        Publicacion p = publicaciones.get(position);
        h.txtNombre.setText(p.getNombre());
        h.txtRS.setText("RS: " + p.getRs());
        h.txtEstado.setText(p.getEstado());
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