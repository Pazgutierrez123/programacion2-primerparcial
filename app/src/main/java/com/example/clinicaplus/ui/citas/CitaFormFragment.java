package com.example.clinicaplus.ui.citas;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.clinicaplus.data.db.ClinicaDatabase;
import com.example.clinicaplus.data.entities.Cita;
import com.example.clinicaplus.data.entities.Paciente;
import com.example.clinicaplus.databinding.FragmentCitaFormBinding;
import com.example.clinicaplus.util.Utils;

public class CitaFormFragment extends Fragment {
    private FragmentCitaFormBinding binding;
    private long id = -1;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentCitaFormBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        if (getArguments() != null) id = getArguments().getLong("id", -1);
        if (id != -1) {
            Cita c = ClinicaDatabase.getInstance(requireContext()).citaDao().findById(id);
            if (c != null) {
                binding.etPacienteId.setText(c.pacienteId == null ? "" : String.valueOf(c.pacienteId));
                binding.etMedicoId.setText(c.medicoId == null ? "" : String.valueOf(c.medicoId));
                binding.etFecha.setText(c.fechaHora);
                binding.etMotivo.setText(c.motivo);
            }
        }
        binding.btnGuardar.setOnClickListener(v -> save());
    }

    private Long safeParseLong(String s) {
        try {
            if (TextUtils.isEmpty(s)) return null;
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private void save() {
        String pacStr = binding.etPacienteId.getText().toString();
        String medStr = binding.etMedicoId.getText().toString(); // por ahora se ignora
        String fecha = binding.etFecha.getText().toString();
        String motivo = binding.etMotivo.getText().toString();

        if (TextUtils.isEmpty(fecha)) { Utils.toast(getContext(), "Fecha requerida"); return; }

        // Parse seguro
        Long pacId = safeParseLong(pacStr);
        if (pacId == null) { Utils.toast(getContext(), "PacienteId inválido o vacío"); return; }

        // Validar existencia de Paciente
        ClinicaDatabase db = ClinicaDatabase.getInstance(requireContext());
        Paciente p = db.pacienteDao().findById(pacId);
        if (p == null) {
            Utils.toast(getContext(), "PacienteId no existe. Crea el paciente primero (o usa 1).");
            return;
        }

        // Médico: hasta tener MedicoDao/CRUD, forzamos a null para evitar FK
        Long medId = null;
        // Si luego agregas MedicoDao, acá parseás y validás igual que Paciente.

        try {
            if (id == -1) {
                db.citaDao().insert(new Cita(pacId, medId, fecha, motivo));
                Utils.toast(getContext(), "Cita creada");
            } else {
                Cita c = new Cita(pacId, medId, fecha, motivo);
                c.id = id;
                db.citaDao().update(c);
                Utils.toast(getContext(), "Cita actualizada");
            }
            // Volver atrás
            requireActivity().onBackPressed();
        } catch (android.database.sqlite.SQLiteConstraintException fk) {
            // Si por alguna razón pasó algo con FKs
            Utils.toast(getContext(), "Error de integridad (FK). Verifique Paciente/Médico.");
        } catch (Exception ex) {
            Utils.toast(getContext(), "Error al guardar: " + ex.getMessage());
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
