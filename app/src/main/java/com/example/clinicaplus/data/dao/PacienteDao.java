
package com.example.clinicaplus.data.dao;
import androidx.room.*;
import com.example.clinicaplus.data.entities.Paciente;
import java.util.List;

@Dao
public interface PacienteDao {
    @Insert long insert(Paciente p);
    @Update int update(Paciente p);
    @Delete int delete(Paciente p);
    @Query("SELECT * FROM pacientes ORDER BY nombre ASC")
    List<Paciente> getAll();
    @Query("SELECT * FROM pacientes WHERE id=:id LIMIT 1")
    Paciente findById(long id);
}
