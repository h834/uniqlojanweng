package yb;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import com.google.android.gms.internal.measurement.zzfy;
import com.google.android.gms.internal.measurement.zzjt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f37154a;

    /* renamed from: b, reason: collision with root package name */
    public long f37155b = -1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f37156c;

    public n(j jVar, String str) {
        this.f37156c = jVar;
        com.google.android.gms.common.internal.r.f(str);
        this.f37154a = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<l> a() {
        Cursor cursor;
        int i10;
        boolean z10;
        j jVar = this.f37156c;
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        String str = this.f37154a;
        Cursor cursor2 = null;
        try {
            try {
                i10 = 1;
                cursor = jVar.q().query("raw_events", new String[]{"rowid", "name", "timestamp", "metadata_fingerprint", "data", "realtime"}, "app_id = ? and rowid > ?", new String[]{str, String.valueOf(this.f37155b)}, null, null, "rowid", "1000");
            } catch (SQLiteException e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
            cursor = cursor2;
        }
        try {
        } catch (SQLiteException e11) {
            e = e11;
            cursor2 = cursor;
            jVar.zzj().f37404i.c("Data loss. Error querying raw events batch. appId", w0.o(str), e);
            if (cursor2 != null) {
                cursor2.close();
            }
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (!cursor.moveToFirst()) {
            List<l> emptyList = Collections.emptyList();
            cursor.close();
            return emptyList;
        }
        while (true) {
            long j10 = cursor.getLong(i11);
            long j11 = cursor.getLong(3);
            if (cursor.getLong(5) == 1) {
                z10 = i10;
            } else {
                z10 = i11;
            }
            byte[] blob = cursor.getBlob(4);
            if (j10 > this.f37155b) {
                this.f37155b = j10;
            }
            try {
                zzfy.zzf.zza zzaVar = (zzfy.zzf.zza) a6.w(zzfy.zzf.zze(), blob);
                String string = cursor.getString(i10);
                if (string == null) {
                    string = "";
                }
                zzaVar.zza(string).zzb(cursor.getLong(2));
                arrayList.add(new l(j10, j11, z10, (zzfy.zzf) ((zzjt) zzaVar.zzai())));
            } catch (IOException e12) {
                jVar.zzj().f37404i.c("Data loss. Failed to merge raw event. appId", w0.o(str), e12);
            }
            if (!cursor.moveToNext()) {
                break;
            }
            i10 = 1;
            i11 = 0;
        }
        cursor.close();
        return arrayList;
    }
}
