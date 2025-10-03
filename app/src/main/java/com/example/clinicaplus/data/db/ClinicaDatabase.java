package com.example.clinicaplus.data.db;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.example.clinicaplus.data.dao.CitaDao;
import com.example.clinicaplus.data.dao.PacienteDao;
import com.example.clinicaplus.data.entities.Cita;
import com.example.clinicaplus.data.entities.Especialidad;
import com.example.clinicaplus.data.entities.Medico;
import com.example.clinicaplus.data.entities.MedicoEspecialidad;
import com.example.clinicaplus.data.entities.Paciente;

/**
 * Base de datos Room para la app de clínica.
 * - exportSchema = true para que Room exporte los esquemas (configurado en build.gradle).
 * - addCallback(onCreate): inserta un Paciente demo al crear la DB para evitar errores FK.
 */
@Database(
        entities = {
                Paciente.class,
                Medico.class,
                Especialidad.class,
                MedicoEspecialidad.class,
                Cita.class
        },
        version = 1,
        exportSchema = true
)
public abstract class ClinicaDatabase extends RoomDatabase {

    private static volatile ClinicaDatabase INSTANCE;

    // --- DAOs expuestos ---
    public abstract PacienteDao pacienteDao();
    public abstract CitaDao citaDao();

    // --- Singleton ---
    public static ClinicaDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (ClinicaDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    ClinicaDatabase.class,
                                    "clinica.db"
                            )
                            // Para demo: consultas en main thread (no recomendado en prod).
                            .allowMainThreadQueries()
                            .fallbackToDestructiveMigration()
                            .addCallback(new RoomDatabase.Callback() {
                                @Override
                                public void onCreate(@NonNull SupportSQLiteDatabase db) {
                                    super.onCreate(db);
                                    // Semilla: crear un Paciente demo (ID autogen -> normalmente 1)
                                    new Thread(() -> {
                                        ClinicaDatabase d = ClinicaDatabase.getInstance(context);
                                        try {
                                            d.pacienteDao().insert(
                                                    new Paciente("Paciente Demo", "123456", "0981-000000")
                                            );
                                        } catch (Exception ignored) { }
                                    }).start();
                                }
                            })
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
