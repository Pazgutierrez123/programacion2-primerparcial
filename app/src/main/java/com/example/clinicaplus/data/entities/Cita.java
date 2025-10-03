
package com.example.clinicaplus.data.entities;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "citas",
    foreignKeys = {
        @ForeignKey(entity = Paciente.class, parentColumns = "id", childColumns = "pacienteId", onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = Medico.class, parentColumns = "id", childColumns = "medicoId", onDelete = ForeignKey.SET_NULL)
    },
    indices = {@Index("pacienteId"), @Index("medicoId")}
)
public class Cita {
    @PrimaryKey(autoGenerate = true)
    public long id;
    public Long pacienteId;
    public Long medicoId;
    public String fechaHora; // simplificado
    public String motivo;

    public Cita(Long pacienteId, Long medicoId, String fechaHora, String motivo){
        this.pacienteId=pacienteId; this.medicoId=medicoId; this.fechaHora=fechaHora; this.motivo=motivo;
    }
}
