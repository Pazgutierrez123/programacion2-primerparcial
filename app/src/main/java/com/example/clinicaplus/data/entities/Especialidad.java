
package com.example.clinicaplus.data.entities;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "especialidades")
public class Especialidad {
    @PrimaryKey(autoGenerate = true)
    public long id;
    public String nombre;
    public Especialidad(String nombre){ this.nombre = nombre; }
}
