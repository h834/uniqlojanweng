package com.google.android.recaptcha.internal;

import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzbq {
    public static final /* synthetic */ int zza = 0;

    @NotNull
    private static final ConcurrentHashMap zzb = new ConcurrentHashMap();

    public static final void zza(int i10, long j10) {
        ConcurrentHashMap concurrentHashMap = zzb;
        Integer valueOf = Integer.valueOf(i10);
        Object obj = concurrentHashMap.get(valueOf);
        if (obj == null) {
            obj = new zzbp();
        }
        zzbp zzbpVar = (zzbp) obj;
        zzbpVar.zzg(zzbpVar.zzb() + 1);
        zzbpVar.zzf(zzbpVar.zzd() + j10);
        zzbpVar.zze(Math.max(j10, zzbpVar.zzc()));
        concurrentHashMap.put(valueOf, zzbpVar);
    }
}
