package com.google.android.gms.internal.p002firebaseauthapi;

import android.app.Activity;
import java.util.Map;
import java.util.concurrent.Executor;
import pe.r;
import w.b;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzaer {
    private static final Map<String, zzaet> zza = new b();

    public static r zza(String str, r rVar, zzady zzadyVar) {
        zza(str, zzadyVar);
        return new zzaeu(rVar, str);
    }

    public static void zza() {
        zza.clear();
    }

    private static void zza(String str, zzady zzadyVar) {
        zza.put(str, new zzaet(zzadyVar, System.currentTimeMillis()));
    }

    public static boolean zza(String str, r rVar, Activity activity, Executor executor) {
        Map<String, zzaet> map = zza;
        if (map.containsKey(str)) {
            zzaet zzaetVar = map.get(str);
            if (System.currentTimeMillis() - zzaetVar.zzb < 120000) {
                zzady zzadyVar = zzaetVar.zza;
                if (zzadyVar == null) {
                    return true;
                }
                zzadyVar.zza(rVar, activity, executor, str);
                return true;
            }
            zza(str, null);
            return false;
        }
        zza(str, null);
        return false;
    }
}
