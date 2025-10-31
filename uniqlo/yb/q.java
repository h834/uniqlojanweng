package yb;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzcf;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class q {
    public static HashSet a(SQLiteDatabase sQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT * FROM " + str + " LIMIT 0", null);
        try {
            Collections.addAll(hashSet, rawQuery.getColumnNames());
            return hashSet;
        } finally {
            rawQuery.close();
        }
    }

    public static void b(w0 w0Var, SQLiteDatabase sQLiteDatabase) {
        File file = new File(zzcf.zza().zza(sQLiteDatabase.getPath()));
        boolean readable = file.setReadable(false, false);
        y0 y0Var = w0Var.f37407r;
        if (!readable) {
            y0Var.a("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            y0Var.a("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            y0Var.a("Failed to turn on database read permission for owner");
        }
        if (!file.setWritable(true, true)) {
            y0Var.a("Failed to turn on database write permission for owner");
        }
    }

    public static void c(w0 w0Var, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) {
        boolean z10;
        y0 y0Var = w0Var.f37407r;
        Cursor cursor = null;
        try {
            try {
                cursor = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                z10 = cursor.moveToFirst();
                cursor.close();
            } catch (SQLiteException e10) {
                y0Var.c("Error querying for table", str, e10);
                if (cursor != null) {
                    cursor.close();
                }
                z10 = false;
            }
            if (!z10) {
                sQLiteDatabase.execSQL(str2);
            }
            try {
                HashSet a10 = a(sQLiteDatabase, str);
                for (String str4 : str3.split(",")) {
                    if (!a10.remove(str4)) {
                        throw new SQLiteException("Table " + str + " is missing required column: " + str4);
                    }
                }
                if (strArr != null) {
                    for (int i10 = 0; i10 < strArr.length; i10 += 2) {
                        if (!a10.remove(strArr[i10])) {
                            sQLiteDatabase.execSQL(strArr[i10 + 1]);
                        }
                    }
                }
                if (!a10.isEmpty()) {
                    y0Var.c("Table has extra columns. table, columns", str, TextUtils.join(", ", a10));
                }
            } catch (SQLiteException e11) {
                w0Var.f37404i.b("Failed to verify columns on table that was just created", str);
                throw e11;
            }
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }
}
