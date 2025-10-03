
package com.example.clinicaplus.data.entities;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "medicos")
public class Medico {
    @PrimaryKey(autoGenerate = true)
    public long id;
    public String nombre;

    public Medico(String nombre) { this.nombre = nombre; }
}
