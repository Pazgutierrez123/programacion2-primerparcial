
package com.example.clinicaplus.ui.citas;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.clinicaplus.data.entities.Cita;
import com.example.clinicaplus.databinding.ItemCitaBinding;
import java.util.List;
import java.util.function.Consumer;

public class CitaListAdapter extends RecyclerView.Adapter<CitaListAdapter.VH> {
    private final List<Cita> items;
    private final Consumer<Cita> onEdit;
    private final Consumer<Cita> onDelete;
    public CitaListAdapter(List<Cita> items, Consumer<Cita> onEdit, Consumer<Cita> onDelete){
        this.items = items; this.onEdit = onEdit; this.onDelete = onDelete;
    }
    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(ItemCitaBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }
    @Override public void onBindViewHolder(@NonNull VH h, int position) {
        Cita c = items.get(position);
        h.binding.tvPaciente.setText("PacienteId: " + c.pacienteId + " - MedicoId: " + c.medicoId);
        h.binding.tvFecha.setText(c.fechaHora + " | " + c.motivo);
        h.binding.btnEditar.setOnClickListener(v -> onEdit.accept(c));
        h.binding.btnEliminar.setOnClickListener(v -> onDelete.accept(c));
    }
    @Override public int getItemCount(){ return items.size(); }
    static class VH extends RecyclerView.ViewHolder {
        ItemCitaBinding binding;
        VH(ItemCitaBinding b){ super(b.getRoot()); binding=b; }
    }
}
