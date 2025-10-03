package com.example.clinicaplus.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.example.clinicaplus.data.entities.Medico;

@Dao
public interface MedicoDao {
    @Insert long insert(Medico m);

    @Query("SELECT * FROM medicos WHERE id = :id LIMIT 1")
    Medico findById(long id);
}
