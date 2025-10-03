
package com.example.clinicaplus.ui.citas;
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
import com.example.clinicaplus.data.entities.Cita;
import com.example.clinicaplus.databinding.FragmentCitaListBinding;
import java.util.List;

public class CitaListFragment extends Fragment {
    private FragmentCitaListBinding binding;
    private CitaListAdapter adapter;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentCitaListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }
    @Override public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        binding.btnAdd.setOnClickListener(v -> Navigation.findNavController(v).navigate(com.example.clinicaplus.R.id.action_citaList_to_citaForm));
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
    }
    @Override public void onResume() {
        super.onResume();
        List<Cita> data = ClinicaDatabase.getInstance(requireContext()).citaDao().getAll();
        binding.tvEmpty.setVisibility(data.isEmpty()?View.VISIBLE:View.GONE);
        adapter = new CitaListAdapter(data, this::editar, this::eliminar);
        binding.recyclerView.setAdapter(adapter);
    }
    private void editar(Cita c){
        Bundle b = new Bundle(); b.putLong("id", c.id);
        Navigation.findNavController(binding.getRoot()).navigate(com.example.clinicaplus.R.id.action_citaList_to_citaForm, b);
    }
    private void eliminar(Cita c){
        ClinicaDatabase.getInstance(requireContext()).citaDao().delete(c);
        onResume();
    }
    @Override public void onDestroyView(){ super.onDestroyView(); binding=null; }
}
