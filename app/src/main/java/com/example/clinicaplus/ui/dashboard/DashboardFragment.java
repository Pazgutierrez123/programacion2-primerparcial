
package com.example.clinicaplus.ui.dashboard;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.clinicaplus.data.db.ClinicaDatabase;
import com.example.clinicaplus.databinding.FragmentDashboardBinding;

public class DashboardFragment extends Fragment {
    private FragmentDashboardBinding binding;
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentDashboardBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }
    @Override public void onResume() {
        super.onResume();
        int pacientes = ClinicaDatabase.getInstance(requireContext()).pacienteDao().getAll().size();
        int citas = ClinicaDatabase.getInstance(requireContext()).citaDao().getAll().size();
        binding.tvSummary.setText("Pacientes: " + pacientes + " | Citas: " + citas);
    }
    @Override public void onDestroyView(){ super.onDestroyView(); binding = null; }
}
