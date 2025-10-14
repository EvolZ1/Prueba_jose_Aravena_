package com.example.prueba_jose_aravena;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class adaptador_tarea extends RecyclerView.Adapter<adaptador_tarea.TareaViewHolder> {

    private List<Tarea_name> lista_Tareas;

    public adaptador_tarea(List<Tarea_name> lista_Tareas) {
        this.lista_Tareas = lista_Tareas;
    }

    @NonNull
    @Override
    public TareaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.tarea_card, parent, false);
        return new TareaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TareaViewHolder holder, int position) {
        Tarea_name tarea = lista_Tareas.get(position);
        holder.txtNombre.setText(tarea.getNombre());
        holder.txtCategoria.setText(tarea.getCategoria());
        holder.txtPrioridad.setText(tarea.getPrioridad());
        holder.txtEstado.setText(tarea.getEstado());
    }

    @Override
    public int getItemCount() {
        return lista_Tareas.size();
    }

    static class TareaViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombre, txtCategoria, txtPrioridad, txtEstado;

        public TareaViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombre = itemView.findViewById(R.id.Tarea);
            txtCategoria = itemView.findViewById(R.id.categoria);
            txtPrioridad = itemView.findViewById(R.id.prioridad);
            txtEstado = itemView.findViewById(R.id.estado);
        }
    }
}
