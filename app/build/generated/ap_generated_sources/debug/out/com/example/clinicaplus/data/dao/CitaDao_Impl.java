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
import com.example.clinicaplus.data.entities.Cita;
import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class CitaDao_Impl implements CitaDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Cita> __insertionAdapterOfCita;

  private final EntityDeletionOrUpdateAdapter<Cita> __deletionAdapterOfCita;

  private final EntityDeletionOrUpdateAdapter<Cita> __updateAdapterOfCita;

  public CitaDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCita = new EntityInsertionAdapter<Cita>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `citas` (`id`,`pacienteId`,`medicoId`,`fechaHora`,`motivo`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Cita entity) {
        statement.bindLong(1, entity.id);
        if (entity.pacienteId == null) {
          statement.bindNull(2);
        } else {
          statement.bindLong(2, entity.pacienteId);
        }
        if (entity.medicoId == null) {
          statement.bindNull(3);
        } else {
          statement.bindLong(3, entity.medicoId);
        }
        if (entity.fechaHora == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.fechaHora);
        }
        if (entity.motivo == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.motivo);
        }
      }
    };
    this.__deletionAdapterOfCita = new EntityDeletionOrUpdateAdapter<Cita>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `citas` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Cita entity) {
        statement.bindLong(1, entity.id);
      }
    };
    this.__updateAdapterOfCita = new EntityDeletionOrUpdateAdapter<Cita>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `citas` SET `id` = ?,`pacienteId` = ?,`medicoId` = ?,`fechaHora` = ?,`motivo` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Cita entity) {
        statement.bindLong(1, entity.id);
        if (entity.pacienteId == null) {
          statement.bindNull(2);
        } else {
          statement.bindLong(2, entity.pacienteId);
        }
        if (entity.medicoId == null) {
          statement.bindNull(3);
        } else {
          statement.bindLong(3, entity.medicoId);
        }
        if (entity.fechaHora == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.fechaHora);
        }
        if (entity.motivo == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.motivo);
        }
        statement.bindLong(6, entity.id);
      }
    };
  }

  @Override
  public long insert(final Cita c) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfCita.insertAndReturnId(c);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public int delete(final Cita c) {
    __db.assertNotSuspendingTransaction();
    int _total = 0;
    __db.beginTransaction();
    try {
      _total += __deletionAdapterOfCita.handle(c);
      __db.setTransactionSuccessful();
      return _total;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public int update(final Cita c) {
    __db.assertNotSuspendingTransaction();
    int _total = 0;
    __db.beginTransaction();
    try {
      _total += __updateAdapterOfCita.handle(c);
      __db.setTransactionSuccessful();
      return _total;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<Cita> getAll() {
    final String _sql = "SELECT `citas`.`id` AS `id`, `citas`.`pacienteId` AS `pacienteId`, `citas`.`medicoId` AS `medicoId`, `citas`.`fechaHora` AS `fechaHora`, `citas`.`motivo` AS `motivo` FROM citas ORDER BY fechaHora DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = 0;
      final int _cursorIndexOfPacienteId = 1;
      final int _cursorIndexOfMedicoId = 2;
      final int _cursorIndexOfFechaHora = 3;
      final int _cursorIndexOfMotivo = 4;
      final List<Cita> _result = new ArrayList<Cita>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Cita _item;
        final Long _tmpPacienteId;
        if (_cursor.isNull(_cursorIndexOfPacienteId)) {
          _tmpPacienteId = null;
        } else {
          _tmpPacienteId = _cursor.getLong(_cursorIndexOfPacienteId);
        }
        final Long _tmpMedicoId;
        if (_cursor.isNull(_cursorIndexOfMedicoId)) {
          _tmpMedicoId = null;
        } else {
          _tmpMedicoId = _cursor.getLong(_cursorIndexOfMedicoId);
        }
        final String _tmpFechaHora;
        if (_cursor.isNull(_cursorIndexOfFechaHora)) {
          _tmpFechaHora = null;
        } else {
          _tmpFechaHora = _cursor.getString(_cursorIndexOfFechaHora);
        }
        final String _tmpMotivo;
        if (_cursor.isNull(_cursorIndexOfMotivo)) {
          _tmpMotivo = null;
        } else {
          _tmpMotivo = _cursor.getString(_cursorIndexOfMotivo);
        }
        _item = new Cita(_tmpPacienteId,_tmpMedicoId,_tmpFechaHora,_tmpMotivo);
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
  public Cita findById(final long id) {
    final String _sql = "SELECT * FROM citas WHERE id=? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfPacienteId = CursorUtil.getColumnIndexOrThrow(_cursor, "pacienteId");
      final int _cursorIndexOfMedicoId = CursorUtil.getColumnIndexOrThrow(_cursor, "medicoId");
      final int _cursorIndexOfFechaHora = CursorUtil.getColumnIndexOrThrow(_cursor, "fechaHora");
      final int _cursorIndexOfMotivo = CursorUtil.getColumnIndexOrThrow(_cursor, "motivo");
      final Cita _result;
      if (_cursor.moveToFirst()) {
        final Long _tmpPacienteId;
        if (_cursor.isNull(_cursorIndexOfPacienteId)) {
          _tmpPacienteId = null;
        } else {
          _tmpPacienteId = _cursor.getLong(_cursorIndexOfPacienteId);
        }
        final Long _tmpMedicoId;
        if (_cursor.isNull(_cursorIndexOfMedicoId)) {
          _tmpMedicoId = null;
        } else {
          _tmpMedicoId = _cursor.getLong(_cursorIndexOfMedicoId);
        }
        final String _tmpFechaHora;
        if (_cursor.isNull(_cursorIndexOfFechaHora)) {
          _tmpFechaHora = null;
        } else {
          _tmpFechaHora = _cursor.getString(_cursorIndexOfFechaHora);
        }
        final String _tmpMotivo;
        if (_cursor.isNull(_cursorIndexOfMotivo)) {
          _tmpMotivo = null;
        } else {
          _tmpMotivo = _cursor.getString(_cursorIndexOfMotivo);
        }
        _result = new Cita(_tmpPacienteId,_tmpMedicoId,_tmpFechaHora,_tmpMotivo);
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
