package com.example.clinicaplus.data.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.clinicaplus.data.entities.Paciente;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class PacienteDao_Impl implements PacienteDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Paciente> __insertionAdapterOfPaciente;

  private final EntityDeletionOrUpdateAdapter<Paciente> __deletionAdapterOfPaciente;

  private final EntityDeletionOrUpdateAdapter<Paciente> __updateAdapterOfPaciente;

  public PacienteDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPaciente = new EntityInsertionAdapter<Paciente>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `pacientes` (`id`,`nombre`,`documento`,`telefono`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Paciente entity) {
        statement.bindLong(1, entity.id);
        if (entity.nombre == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.nombre);
        }
        if (entity.documento == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.documento);
        }
        if (entity.telefono == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.telefono);
        }
      }
    };
    this.__deletionAdapterOfPaciente = new EntityDeletionOrUpdateAdapter<Paciente>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `pacientes` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Paciente entity) {
        statement.bindLong(1, entity.id);
      }
    };
    this.__updateAdapterOfPaciente = new EntityDeletionOrUpdateAdapter<Paciente>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `pacientes` SET `id` = ?,`nombre` = ?,`documento` = ?,`telefono` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Paciente entity) {
        statement.bindLong(1, entity.id);
        if (entity.nombre == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.nombre);
        }
        if (entity.documento == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.documento);
        }
        if (entity.telefono == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.telefono);
        }
        statement.bindLong(5, entity.id);
      }
    };
  }

  @Override
  public long insert(final Paciente p) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfPaciente.insertAndReturnId(p);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public int delete(final Paciente p) {
    __db.assertNotSuspendingTransaction();
    int _total = 0;
    __db.beginTransaction();
    try {
      _total += __deletionAdapterOfPaciente.handle(p);
      __db.setTransactionSuccessful();
      return _total;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public int update(final Paciente p) {
    __db.assertNotSuspendingTransaction();
    int _total = 0;
    __db.beginTransaction();
    try {
      _total += __updateAdapterOfPaciente.handle(p);
      __db.setTransactionSuccessful();
      return _total;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<Paciente> getAll() {
    final String _sql = "SELECT `pacientes`.`id` AS `id`, `pacientes`.`nombre` AS `nombre`, `pacientes`.`documento` AS `documento`, `pacientes`.`telefono` AS `telefono` FROM pacientes ORDER BY nombre ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = 0;
      final int _cursorIndexOfNombre = 1;
      final int _cursorIndexOfDocumento = 2;
      final int _cursorIndexOfTelefono = 3;
      final List<Paciente> _result = new ArrayList<Paciente>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Paciente _item;
        final String _tmpNombre;
        if (_cursor.isNull(_cursorIndexOfNombre)) {
          _tmpNombre = null;
        } else {
          _tmpNombre = _cursor.getString(_cursorIndexOfNombre);
        }
        final String _tmpDocumento;
        if (_cursor.isNull(_cursorIndexOfDocumento)) {
          _tmpDocumento = null;
        } else {
          _tmpDocumento = _cursor.getString(_cursorIndexOfDocumento);
        }
        final String _tmpTelefono;
        if (_cursor.isNull(_cursorIndexOfTelefono)) {
          _tmpTelefono = null;
        } else {
          _tmpTelefono = _cursor.getString(_cursorIndexOfTelefono);
        }
        _item = new Paciente(_tmpNombre,_tmpDocumento,_tmpTelefono);
        _item.id = _cursor.getLong(_cursorIndexOfId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public Paciente findById(final long id) {
    final String _sql = "SELECT * FROM pacientes WHERE id=? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfNombre = CursorUtil.getColumnIndexOrThrow(_cursor, "nombre");
      final int _cursorIndexOfDocumento = CursorUtil.getColumnIndexOrThrow(_cursor, "documento");
      final int _cursorIndexOfTelefono = CursorUtil.getColumnIndexOrThrow(_cursor, "telefono");
      final Paciente _result;
      if (_cursor.moveToFirst()) {
        final String _tmpNombre;
        if (_cursor.isNull(_cursorIndexOfNombre)) {
          _tmpNombre = null;
        } else {
          _tmpNombre = _cursor.getString(_cursorIndexOfNombre);
        }
        final String _tmpDocumento;
        if (_cursor.isNull(_cursorIndexOfDocumento)) {
          _tmpDocumento = null;
        } else {
          _tmpDocumento = _cursor.getString(_cursorIndexOfDocumento);
        }
        final String _tmpTelefono;
        if (_cursor.isNull(_cursorIndexOfTelefono)) {
          _tmpTelefono = null;
        } else {
          _tmpTelefono = _cursor.getString(_cursorIndexOfTelefono);
        }
        _result = new Paciente(_tmpNombre,_tmpDocumento,_tmpTelefono);
        _result.id = _cursor.getLong(_cursorIndexOfId);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
