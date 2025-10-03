package com.example.clinicaplus.data.entities;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;

/**
 * Tabla de unión N:M entre Médicos y Especialidades.
 * - Índices en medicoId y especialidadId para evitar scans completos en updates/deletes.
 * - onDelete CASCADE para mantener integridad referencial.
 */
@Entity(
        tableName = "medico_especialidad",
        primaryKeys = {"medicoId", "especialidadId"},
        indices = {
                @Index("medicoId"),
                @Index("especialidadId")
        },
        foreignKeys = {
                @ForeignKey(
                        entity = Medico.class,
                        parentColumns = "id",
                        childColumns = "medicoId",
                        onDelete = ForeignKey.CASCADE
                ),
                @ForeignKey(
                        entity = Especialidad.class,
                        parentColumns = "id",
                        childColumns = "especialidadId",
                        onDelete = ForeignKey.CASCADE
                )
        }
)
public class MedicoEspecialidad {
    public long medicoId;
    public long especialidadId;

    public MedicoEspecialidad(long medicoId, long especialidadId) {
        this.medicoId = medicoId;
        this.especialidadId = especialidadId;
    }
}

