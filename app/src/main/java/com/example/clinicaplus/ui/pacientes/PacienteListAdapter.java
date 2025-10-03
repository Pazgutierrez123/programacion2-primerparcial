
package com.example.clinicaplus.ui.pacientes;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.clinicaplus.data.entities.Paciente;
import com.example.clinicaplus.databinding.ItemPacienteBinding;
import java.util.List;
import java.util.function.Consumer;

public class PacienteListAdapter extends RecyclerView.Adapter<PacienteListAdapter.VH> {
    private final List<Paciente> items;
    private final Consumer<Paciente> onEdit;
    private final Consumer<Paciente> onDelete;
    public PacienteListAdapter(List<Paciente> items, Consumer<Paciente> onEdit, Consumer<Paciente> onDelete){
        this.items = items; this.onEdit = onEdit; this.onDelete = onDelete;
    }
    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(ItemPacienteBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }
    @Override public void onBindViewHolder(@NonNull VH h, int position) {
        Paciente p = items.get(position);
        h.binding.tvNombre.setText(p.nombre);
        h.binding.tvDocumento.setText(p.documento);
        h.binding.btnEditar.setOnClickListener(v -> onEdit.accept(p));
        h.binding.btnEliminar.setOnClickListener(v -> onDelete.accept(p));
    }
    @Override public int getItemCount(){ return items.size(); }
    static class VH extends RecyclerView.ViewHolder {
        ItemPacienteBinding binding;
        VH(ItemPacienteBinding b){ super(b.getRoot()); binding=b; }
    }
}
