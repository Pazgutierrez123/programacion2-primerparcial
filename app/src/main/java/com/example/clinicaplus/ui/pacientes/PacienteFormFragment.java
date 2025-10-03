
package com.example.clinicaplus.ui.pacientes;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.clinicaplus.data.db.ClinicaDatabase;
import com.example.clinicaplus.data.entities.Paciente;
import com.example.clinicaplus.databinding.FragmentPacienteFormBinding;
import com.example.clinicaplus.util.Utils;

public class PacienteFormFragment extends Fragment {
    private FragmentPacienteFormBinding binding;
    private long id = -1;
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentPacienteFormBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }
    @Override public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        if(getArguments()!=null) id = getArguments().getLong("id", -1);
        if(id!=-1){
            Paciente p = ClinicaDatabase.getInstance(requireContext()).pacienteDao().findById(id);
            if(p!=null){
                binding.etNombre.setText(p.nombre);
                binding.etDocumento.setText(p.documento);
                binding.etTelefono.setText(p.telefono);
            }
        }
        binding.btnGuardar.setOnClickListener(v -> save());
    }
    private void save(){
        String nombre = binding.etNombre.getText().toString();
        String doc = binding.etDocumento.getText().toString();
        String tel = binding.etTelefono.getText().toString();
        if(TextUtils.isEmpty(nombre)){ Utils.toast(getContext(),"Nombre requerido"); return; }
        if(id==-1){
            ClinicaDatabase.getInstance(requireContext()).pacienteDao().insert(new Paciente(nombre, doc, tel));
            Utils.toast(getContext(),"Paciente creado");
        } else {
            Paciente p = new Paciente(nombre, doc, tel);
            p.id = id;
            ClinicaDatabase.getInstance(requireContext()).pacienteDao().update(p);
            Utils.toast(getContext(),"Paciente actualizado");
        }
        requireActivity().onBackPressed();
    }
    @Override public void onDestroyView(){ super.onDestroyView(); binding=null; }
}
