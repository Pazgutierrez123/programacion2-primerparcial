
package com.example.clinicaplus.data.entities;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "pacientes")
public class Paciente {
    @PrimaryKey(autoGenerate = true)
    public long id;
    public String nombre;
    public String documento;
    public String telefono;

    public Paciente(String nombre, String documento, String telefono) {
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
    }
}
