package yb;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzpn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class u2 implements Callable<List<m5>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u5 f37326a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f37327b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h2 f37328c;

    public u2(h2 h2Var, u5 u5Var, Bundle bundle) {
        this.f37326a = u5Var;
        this.f37327b = bundle;
        this.f37328c = h2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.List] */
    @Override // java.util.concurrent.Callable
    public final List<m5> call() {
        String str;
        ArrayList arrayList;
        h2 h2Var = this.f37328c;
        h2Var.f36980a.X();
        s5 s5Var = h2Var.f36980a;
        s5Var.zzl().i();
        if (zzpn.zza()) {
            e M = s5Var.M();
            u5 u5Var = this.f37326a;
            if (M.v(u5Var.f37339a, b0.G0) && (str = u5Var.f37339a) != null) {
                Bundle bundle = this.f37327b;
                if (bundle != null) {
                    int[] intArray = bundle.getIntArray("uriSources");
                    long[] longArray = bundle.getLongArray("uriTimestamps");
                    if (intArray != null) {
                        if (longArray != null && longArray.length == intArray.length) {
                            for (int i10 = 0; i10 < intArray.length; i10++) {
                                j jVar = s5Var.f37279c;
                                s5.t(jVar);
                                int i11 = intArray[i10];
                                long j10 = longArray[i10];
                                com.google.android.gms.common.internal.r.f(str);
                                jVar.i();
                                jVar.m();
                                try {
                                    int delete = jVar.q().delete("trigger_uris", "app_id=? and source=? and timestamp_millis<=?", new String[]{str, String.valueOf(i11), String.valueOf(j10)});
                                    jVar.zzj().f37411w.d("Pruned " + delete + " trigger URIs. appId, source, timestamp", str, Integer.valueOf(i11), Long.valueOf(j10));
                                } catch (SQLiteException e10) {
                                    jVar.zzj().f37404i.c("Error pruning trigger URIs. appId", w0.o(str), e10);
                                }
                            }
                        } else {
                            s5Var.zzj().f37404i.a("Uri sources and timestamps do not match");
                        }
                    }
                }
                j jVar2 = s5Var.f37279c;
                s5.t(jVar2);
                com.google.android.gms.common.internal.r.f(str);
                jVar2.i();
                jVar2.m();
                ArrayList arrayList2 = new ArrayList();
                Cursor cursor = null;
                try {
                    try {
                        cursor = jVar2.q().query("trigger_uris", new String[]{"trigger_uri", "timestamp_millis", "source"}, "app_id=?", new String[]{str}, null, null, "rowid", null);
                    } catch (SQLiteException e11) {
                        jVar2.zzj().f37404i.c("Error querying trigger uris. appId", w0.o(str), e11);
                        ?? emptyList = Collections.emptyList();
                        arrayList = emptyList;
                        if (cursor != null) {
                            cursor.close();
                            arrayList = emptyList;
                        }
                    }
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        arrayList = arrayList2;
                        return arrayList;
                    }
                    do {
                        String string = cursor.getString(0);
                        if (string == null) {
                            string = "";
                        }
                        arrayList2.add(new m5(string, cursor.getLong(1), cursor.getInt(2)));
                    } while (cursor.moveToNext());
                    cursor.close();
                    arrayList = arrayList2;
                    return arrayList;
                } catch (Throwable th2) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th2;
                }
            }
        }
        return new ArrayList();
    }
}
