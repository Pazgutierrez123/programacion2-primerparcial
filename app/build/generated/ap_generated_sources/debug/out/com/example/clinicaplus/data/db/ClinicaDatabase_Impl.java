package com.example.clinicaplus.data.db;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.example.clinicaplus.data.dao.CitaDao;
import com.example.clinicaplus.data.dao.CitaDao_Impl;
import com.example.clinicaplus.data.dao.PacienteDao;
import com.example.clinicaplus.data.dao.PacienteDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ClinicaDatabase_Impl extends ClinicaDatabase {
  private volatile PacienteDao _pacienteDao;

  private volatile CitaDao _citaDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `pacientes` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nombre` TEXT, `documento` TEXT, `telefono` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `medicos` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nombre` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `especialidades` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nombre` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `medico_especialidad` (`medicoId` INTEGER NOT NULL, `especialidadId` INTEGER NOT NULL, PRIMARY KEY(`medicoId`, `especialidadId`), FOREIGN KEY(`medicoId`) REFERENCES `medicos`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`especialidadId`) REFERENCES `especialidades`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_medico_especialidad_medicoId` ON `medico_especialidad` (`medicoId`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_medico_especialidad_especialidadId` ON `medico_especialidad` (`especialidadId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `citas` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `pacienteId` INTEGER, `medicoId` INTEGER, `fechaHora` TEXT, `motivo` TEXT, FOREIGN KEY(`pacienteId`) REFERENCES `pacientes`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`medicoId`) REFERENCES `medicos`(`id`) ON UPDATE NO ACTION ON DELETE SET NULL )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_citas_pacienteId` ON `citas` (`pacienteId`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_citas_medicoId` ON `citas` (`medicoId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '27a01b12750c0ae174a0b2ae3601de6b')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `pacientes`");
        db.execSQL("DROP TABLE IF EXISTS `medicos`");
        db.execSQL("DROP TABLE IF EXISTS `especialidades`");
        db.execSQL("DROP TABLE IF EXISTS `medico_especialidad`");
        db.execSQL("DROP TABLE IF EXISTS `citas`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsPacientes = new HashMap<String, TableInfo.Column>(4);
        _columnsPacientes.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPacientes.put("nombre", new TableInfo.Column("nombre", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPacientes.put("documento", new TableInfo.Column("documento", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPacientes.put("telefono", new TableInfo.Column("telefono", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPacientes = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPacientes = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPacientes = new TableInfo("pacientes", _columnsPacientes, _foreignKeysPacientes, _indicesPacientes);
        final TableInfo _existingPacientes = TableInfo.read(db, "pacientes");
        if (!_infoPacientes.equals(_existingPacientes)) {
          return new RoomOpenHelper.ValidationResult(false, "pacientes(com.example.clinicaplus.data.entities.Paciente).\n"
                  + " Expected:\n" + _infoPacientes + "\n"
                  + " Found:\n" + _existingPacientes);
        }
        final HashMap<String, TableInfo.Column> _columnsMedicos = new HashMap<String, TableInfo.Column>(2);
        _columnsMedicos.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicos.put("nombre", new TableInfo.Column("nombre", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMedicos = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMedicos = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMedicos = new TableInfo("medicos", _columnsMedicos, _foreignKeysMedicos, _indicesMedicos);
        final TableInfo _existingMedicos = TableInfo.read(db, "medicos");
        if (!_infoMedicos.equals(_existingMedicos)) {
          return new RoomOpenHelper.ValidationResult(false, "medicos(com.example.clinicaplus.data.entities.Medico).\n"
                  + " Expected:\n" + _infoMedicos + "\n"
                  + " Found:\n" + _existingMedicos);
        }
        final HashMap<String, TableInfo.Column> _columnsEspecialidades = new HashMap<String, TableInfo.Column>(2);
        _columnsEspecialidades.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEspecialidades.put("nombre", new TableInfo.Column("nombre", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysEspecialidades = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesEspecialidades = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoEspecialidades = new TableInfo("especialidades", _columnsEspecialidades, _foreignKeysEspecialidades, _indicesEspecialidades);
        final TableInfo _existingEspecialidades = TableInfo.read(db, "especialidades");
        if (!_infoEspecialidades.equals(_existingEspecialidades)) {
          return new RoomOpenHelper.ValidationResult(false, "especialidades(com.example.clinicaplus.data.entities.Especialidad).\n"
                  + " Expected:\n" + _infoEspecialidades + "\n"
                  + " Found:\n" + _existingEspecialidades);
        }
        final HashMap<String, TableInfo.Column> _columnsMedicoEspecialidad = new HashMap<String, TableInfo.Column>(2);
        _columnsMedicoEspecialidad.put("medicoId", new TableInfo.Column("medicoId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicoEspecialidad.put("especialidadId", new TableInfo.Column("especialidadId", "INTEGER", true, 2, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMedicoEspecialidad = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysMedicoEspecialidad.add(new TableInfo.ForeignKey("medicos", "CASCADE", "NO ACTION", Arrays.asList("medicoId"), Arrays.asList("id")));
        _foreignKeysMedicoEspecialidad.add(new TableInfo.ForeignKey("especialidades", "CASCADE", "NO ACTION", Arrays.asList("especialidadId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesMedicoEspecialidad = new HashSet<TableInfo.Index>(2);
        _indicesMedicoEspecialidad.add(new TableInfo.Index("index_medico_especialidad_medicoId", false, Arrays.asList("medicoId"), Arrays.asList("ASC")));
        _indicesMedicoEspecialidad.add(new TableInfo.Index("index_medico_especialidad_especialidadId", false, Arrays.asList("especialidadId"), Arrays.asList("ASC")));
        final TableInfo _infoMedicoEspecialidad = new TableInfo("medico_especialidad", _columnsMedicoEspecialidad, _foreignKeysMedicoEspecialidad, _indicesMedicoEspecialidad);
        final TableInfo _existingMedicoEspecialidad = TableInfo.read(db, "medico_especialidad");
        if (!_infoMedicoEspecialidad.equals(_existingMedicoEspecialidad)) {
          return new RoomOpenHelper.ValidationResult(false, "medico_especialidad(com.example.clinicaplus.data.entities.MedicoEspecialidad).\n"
                  + " Expected:\n" + _infoMedicoEspecialidad + "\n"
                  + " Found:\n" + _existingMedicoEspecialidad);
        }
        final HashMap<String, TableInfo.Column> _columnsCitas = new HashMap<String, TableInfo.Column>(5);
        _columnsCitas.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitas.put("pacienteId", new TableInfo.Column("pacienteId", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitas.put("medicoId", new TableInfo.Column("medicoId", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitas.put("fechaHora", new TableInfo.Column("fechaHora", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitas.put("motivo", new TableInfo.Column("motivo", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCitas = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysCitas.add(new TableInfo.ForeignKey("pacientes", "CASCADE", "NO ACTION", Arrays.asList("pacienteId"), Arrays.asList("id")));
        _foreignKeysCitas.add(new TableInfo.ForeignKey("medicos", "SET NULL", "NO ACTION", Arrays.asList("medicoId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesCitas = new HashSet<TableInfo.Index>(2);
        _indicesCitas.add(new TableInfo.Index("index_citas_pacienteId", false, Arrays.asList("pacienteId"), Arrays.asList("ASC")));
        _indicesCitas.add(new TableInfo.Index("index_citas_medicoId", false, Arrays.asList("medicoId"), Arrays.asList("ASC")));
        final TableInfo _infoCitas = new TableInfo("citas", _columnsCitas, _foreignKeysCitas, _indicesCitas);
        final TableInfo _existingCitas = TableInfo.read(db, "citas");
        if (!_infoCitas.equals(_existingCitas)) {
          return new RoomOpenHelper.ValidationResult(false, "citas(com.example.clinicaplus.data.entities.Cita).\n"
                  + " Expected:\n" + _infoCitas + "\n"
                  + " Found:\n" + _existingCitas);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "27a01b12750c0ae174a0b2ae3601de6b", "d56967ab13299227b438e6bfd57b3b37");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "pacientes","medicos","especialidades","medico_especialidad","citas");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `pacientes`");
      _db.execSQL("DELETE FROM `medicos`");
      _db.execSQL("DELETE FROM `especialidades`");
      _db.execSQL("DELETE FROM `medico_especialidad`");
      _db.execSQL("DELETE FROM `citas`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(PacienteDao.class, PacienteDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CitaDao.class, CitaDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public PacienteDao pacienteDao() {
    if (_pacienteDao != null) {
      return _pacienteDao;
    } else {
      synchronized(this) {
        if(_pacienteDao == null) {
          _pacienteDao = new PacienteDao_Impl(this);
        }
        return _pacienteDao;
      }
    }
  }

  @Override
  public CitaDao citaDao() {
    if (_citaDao != null) {
      return _citaDao;
    } else {
      synchronized(this) {
        if(_citaDao == null) {
          _citaDao = new CitaDao_Impl(this);
        }
        return _citaDao;
      }
    }
  }
}
