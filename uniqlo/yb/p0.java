package yb;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class p0 extends h1 {

    /* renamed from: d, reason: collision with root package name */
    public final s0 f37191d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f37192e;

    public p0(d2 d2Var) {
        super(d2Var);
        this.f37191d = new s0(this, zza());
    }

    public static long s(SQLiteDatabase sQLiteDatabase) {
        Cursor cursor = null;
        try {
            cursor = sQLiteDatabase.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
            if (cursor.moveToFirst()) {
                long j10 = cursor.getLong(0);
                cursor.close();
                return j10;
            }
            cursor.close();
            return -1L;
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    @Override // yb.h1
    public final boolean r() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005c A[Catch: all -> 0x004b, SQLiteException -> 0x004d, SQLiteFullException -> 0x004f, SQLiteDatabaseLockedException -> 0x00ae, TRY_ENTER, TryCatch #7 {SQLiteDatabaseLockedException -> 0x00ae, SQLiteFullException -> 0x004f, SQLiteException -> 0x004d, all -> 0x004b, blocks: (B:75:0x0040, B:77:0x0046, B:17:0x005c, B:19:0x007e, B:20:0x0096), top: B:74:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a1  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(byte[] bArr, int i10) {
        SQLiteDatabase sQLiteDatabase;
        Cursor cursor;
        long j10;
        i();
        ?? r22 = 0;
        if (this.f37192e) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", Integer.valueOf(i10));
        contentValues.put("entry", bArr);
        int i11 = 0;
        int i12 = 5;
        for (int i13 = 5; i11 < i13; i13 = 5) {
            Cursor cursor2 = null;
            r8 = null;
            cursor2 = null;
            Cursor cursor3 = null;
            Cursor cursor4 = null;
            cursor2 = null;
            SQLiteDatabase sQLiteDatabase2 = null;
            try {
                sQLiteDatabase = w();
                try {
                    if (sQLiteDatabase == null) {
                        this.f37192e = true;
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                        }
                        return r22;
                    }
                    sQLiteDatabase.beginTransaction();
                    Cursor rawQuery = sQLiteDatabase.rawQuery("select count(1) from messages", null);
                    if (rawQuery != 0) {
                        try {
                            if (rawQuery.moveToFirst()) {
                                j10 = rawQuery.getLong(r22);
                                if (j10 >= 100000) {
                                    zzj().f37404i.a("Data loss, local db full");
                                    long j11 = (100000 - j10) + 1;
                                    String[] strArr = new String[1];
                                    strArr[r22] = Long.toString(j11);
                                    long delete = sQLiteDatabase.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", strArr);
                                    if (delete != j11) {
                                        zzj().f37404i.d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j11), Long.valueOf(delete), Long.valueOf(j11 - delete));
                                    }
                                }
                                sQLiteDatabase.insertOrThrow("messages", null, contentValues);
                                sQLiteDatabase.setTransactionSuccessful();
                                sQLiteDatabase.endTransaction();
                                if (rawQuery != 0) {
                                    rawQuery.close();
                                }
                                sQLiteDatabase.close();
                                return true;
                            }
                        } catch (SQLiteDatabaseLockedException unused) {
                            cursor4 = rawQuery;
                            SystemClock.sleep(i12);
                            i12 += 20;
                            if (cursor4 != null) {
                                cursor4.close();
                            }
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.close();
                            }
                            i11++;
                            r22 = 0;
                        } catch (SQLiteFullException e10) {
                            e = e10;
                            cursor2 = rawQuery;
                            try {
                                zzj().f37404i.b("Error writing entry; local database full", e);
                                this.f37192e = true;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.close();
                                }
                                i11++;
                                r22 = 0;
                            } catch (Throwable th2) {
                                th = th2;
                                if (cursor2 != null) {
                                }
                                if (sQLiteDatabase != null) {
                                }
                                throw th;
                            }
                        } catch (SQLiteException e11) {
                            e = e11;
                            cursor3 = rawQuery;
                            cursor = cursor3;
                            sQLiteDatabase2 = sQLiteDatabase;
                            if (sQLiteDatabase2 != null) {
                                try {
                                    if (sQLiteDatabase2.inTransaction()) {
                                        sQLiteDatabase2.endTransaction();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    sQLiteDatabase = sQLiteDatabase2;
                                    cursor2 = cursor;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.close();
                                    }
                                    throw th;
                                }
                            }
                            zzj().f37404i.b("Error writing entry to local database", e);
                            this.f37192e = true;
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (sQLiteDatabase2 != null) {
                                sQLiteDatabase2.close();
                            }
                            i11++;
                            r22 = 0;
                        } catch (Throwable th4) {
                            th = th4;
                            cursor2 = rawQuery;
                            if (cursor2 != null) {
                            }
                            if (sQLiteDatabase != null) {
                            }
                            throw th;
                        }
                    }
                    j10 = 0;
                    if (j10 >= 100000) {
                    }
                    sQLiteDatabase.insertOrThrow("messages", null, contentValues);
                    sQLiteDatabase.setTransactionSuccessful();
                    sQLiteDatabase.endTransaction();
                    if (rawQuery != 0) {
                    }
                    sQLiteDatabase.close();
                    return true;
                } catch (SQLiteDatabaseLockedException unused2) {
                } catch (SQLiteFullException e12) {
                    e = e12;
                } catch (SQLiteException e13) {
                    e = e13;
                }
            } catch (SQLiteDatabaseLockedException unused3) {
                sQLiteDatabase = null;
            } catch (SQLiteFullException e14) {
                e = e14;
                sQLiteDatabase = null;
            } catch (SQLiteException e15) {
                e = e15;
                cursor = null;
            } catch (Throwable th5) {
                th = th5;
                sQLiteDatabase = null;
            }
        }
        zzj().f37411w.a("Failed to write entry to local database");
        return false;
    }

    public final void u() {
        int delete;
        i();
        try {
            SQLiteDatabase w10 = w();
            if (w10 != null && (delete = w10.delete("messages", null, null) + 0) > 0) {
                zzj().f37411w.b("Reset local analytics data. records", Integer.valueOf(delete));
            }
        } catch (SQLiteException e10) {
            zzj().f37404i.b("Error resetting local analytics data. error", e10);
        }
    }

    public final boolean v() {
        i();
        if (this.f37192e || !zza().getDatabasePath("google_app_measurement_local.db").exists()) {
            return false;
        }
        int i10 = 5;
        for (int i11 = 0; i11 < 5; i11++) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                SQLiteDatabase w10 = w();
                if (w10 == null) {
                    this.f37192e = true;
                    if (w10 != null) {
                        w10.close();
                    }
                    return false;
                }
                w10.beginTransaction();
                w10.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                w10.setTransactionSuccessful();
                w10.endTransaction();
                w10.close();
                return true;
            } catch (SQLiteDatabaseLockedException unused) {
                SystemClock.sleep(i10);
                i10 += 20;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            } catch (SQLiteFullException e10) {
                zzj().f37404i.b("Error deleting app launch break from local database", e10);
                this.f37192e = true;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            } catch (SQLiteException e11) {
                if (0 != 0) {
                    try {
                        if (sQLiteDatabase.inTransaction()) {
                            sQLiteDatabase.endTransaction();
                        }
                    } catch (Throwable th2) {
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                        throw th2;
                    }
                }
                zzj().f37404i.b("Error deleting app launch break from local database", e11);
                this.f37192e = true;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            }
        }
        zzj().f37407r.a("Error deleting app launch break from local database in reasonable time");
        return false;
    }

    public final SQLiteDatabase w() {
        if (this.f37192e) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f37191d.getWritableDatabase();
        if (writableDatabase == null) {
            this.f37192e = true;
            return null;
        }
        return writableDatabase;
    }
}
