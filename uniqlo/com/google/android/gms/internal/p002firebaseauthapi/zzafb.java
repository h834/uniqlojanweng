package com.google.android.gms.internal.p002firebaseauthapi;

import a0.a;
import a0.f;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import w.b;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzafb {
    private static final Map<String, zzafe> zza = new b();
    private static final Map<String, List<WeakReference<zzafd>>> zzb = new b();

    private static String zza(String str, int i10, boolean z10) {
        if (z10) {
            return "http://[" + str + "]:" + i10 + "/";
        }
        return "http://" + str + ":" + i10 + "/";
    }

    @NonNull
    public static String zzb(String str) {
        zzafe zzafeVar;
        String str2;
        Map<String, zzafe> map = zza;
        synchronized (map) {
            zzafeVar = map.get(str);
        }
        if (zzafeVar != null) {
            str2 = a.k("", zza(zzafeVar.zzb(), zzafeVar.zza(), zzafeVar.zzb().contains(":")));
        } else {
            str2 = "https://";
        }
        return f.h(str2, "www.googleapis.com/identitytoolkit/v3/relyingparty");
    }

    @NonNull
    public static String zzc(String str) {
        zzafe zzafeVar;
        String str2;
        Map<String, zzafe> map = zza;
        synchronized (map) {
            zzafeVar = map.get(str);
        }
        if (zzafeVar != null) {
            str2 = a.k("", zza(zzafeVar.zzb(), zzafeVar.zza(), zzafeVar.zzb().contains(":")));
        } else {
            str2 = "https://";
        }
        return f.h(str2, "identitytoolkit.googleapis.com/v2");
    }

    @NonNull
    public static String zzd(String str) {
        zzafe zzafeVar;
        String str2;
        Map<String, zzafe> map = zza;
        synchronized (map) {
            zzafeVar = map.get(str);
        }
        if (zzafeVar != null) {
            str2 = a.k("", zza(zzafeVar.zzb(), zzafeVar.zza(), zzafeVar.zzb().contains(":")));
        } else {
            str2 = "https://";
        }
        return f.h(str2, "securetoken.googleapis.com/v1");
    }

    @NonNull
    public static String zza(String str) {
        zzafe zzafeVar;
        Map<String, zzafe> map = zza;
        synchronized (map) {
            zzafeVar = map.get(str);
        }
        if (zzafeVar != null) {
            return f.h(zza(zzafeVar.zzb(), zzafeVar.zza(), zzafeVar.zzb().contains(":")), "emulator/auth/handler");
        }
        throw new IllegalStateException("Tried to get the emulator widget endpoint, but no emulator endpoint overrides found.");
    }

    public static void zza(String str, zzafd zzafdVar) {
        Map<String, List<WeakReference<zzafd>>> map = zzb;
        synchronized (map) {
            if (map.containsKey(str)) {
                map.get(str).add(new WeakReference<>(zzafdVar));
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new WeakReference(zzafdVar));
                map.put(str, arrayList);
            }
        }
    }

    public static boolean zza(@NonNull fe.f fVar) {
        Map<String, zzafe> map = zza;
        fVar.a();
        return map.containsKey(fVar.f13784c.f13794a);
    }

    public static void zza(@NonNull fe.f fVar, @NonNull String str, int i10) {
        fVar.a();
        String str2 = fVar.f13784c.f13794a;
        Map<String, zzafe> map = zza;
        synchronized (map) {
            map.put(str2, new zzafe(str, i10));
        }
        Map<String, List<WeakReference<zzafd>>> map2 = zzb;
        synchronized (map2) {
            if (map2.containsKey(str2)) {
                Iterator<WeakReference<zzafd>> it = map2.get(str2).iterator();
                boolean z10 = false;
                while (it.hasNext()) {
                    zzafd zzafdVar = it.next().get();
                    if (zzafdVar != null) {
                        zzafdVar.zza();
                        z10 = true;
                    }
                }
                if (!z10) {
                    zza.remove(str2);
                }
            }
        }
    }
}
