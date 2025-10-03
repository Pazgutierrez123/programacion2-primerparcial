
package com.example.clinicaplus.ui.pacientes;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.clinicaplus.data.db.ClinicaDatabase;
import com.example.clinicaplus.data.entities.Paciente;
import com.example.clinicaplus.databinding.FragmentPacienteListBinding;
import java.util.List;

public class PacienteListFragment extends Fragment {
    private FragmentPacienteListBinding binding;
    private PacienteListAdapter adapter;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentPacienteListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }
    @Override public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        binding.btnAdd.setOnClickListener(v -> Navigation.findNavController(v).navigate(com.example.clinicaplus.R.id.action_pacienteList_to_pacienteForm));
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
    }
    @Override public void onResume() {
        super.onResume();
        List<Paciente> data = ClinicaDatabase.getInstance(requireContext()).pacienteDao().getAll();
        binding.tvEmpty.setVisibility(data.isEmpty()?View.VISIBLE:View.GONE);
        adapter = new PacienteListAdapter(data, this::editar, this::eliminar);
        binding.recyclerView.setAdapter(adapter);
    }
    private void editar(Paciente p){
        Bundle b = new Bundle(); b.putLong("id", p.id);
        Navigation.findNavController(binding.getRoot()).navigate(com.example.clinicaplus.R.id.action_pacienteList_to_pacienteForm, b);
    }
    private void eliminar(Paciente p){
        ClinicaDatabase.getInstance(requireContext()).pacienteDao().delete(p);
        onResume();
    }
    @Override public void onDestroyView(){ super.onDestroyView(); binding=null; }
}
