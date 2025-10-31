package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.1.2 */
/* loaded from: classes.dex */
public final class zzku<K, V> {
    public static <K, V> int zza(zzkt<K, V> zzktVar, K k10, V v4) {
        return zzjm.zza(zzktVar.zza, 1, k10) + zzjm.zza(zzktVar.zzc, 2, v4);
    }

    public static <K, V> void zza(zzjc zzjcVar, zzkt<K, V> zzktVar, K k10, V v4) {
        zzjm.zza(zzjcVar, zzktVar.zza, 1, k10);
        zzjm.zza(zzjcVar, zzktVar.zzc, 2, v4);
    }
}
