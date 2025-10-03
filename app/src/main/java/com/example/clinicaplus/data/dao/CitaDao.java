
package com.example.clinicaplus.data.dao;
import androidx.room.*;
import com.example.clinicaplus.data.entities.Cita;
import java.util.List;

@Dao
public interface CitaDao {
    @Insert long insert(Cita c);
    @Update int update(Cita c);
    @Delete int delete(Cita c);
    @Query("SELECT * FROM citas ORDER BY fechaHora DESC")
    List<Cita> getAll();
    @Query("SELECT * FROM citas WHERE id=:id LIMIT 1")
    Cita findById(long id);
}
