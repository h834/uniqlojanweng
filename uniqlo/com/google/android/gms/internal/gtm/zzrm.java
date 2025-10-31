package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;
import mb.c;
import mp.t;

/* compiled from: com.google.android.gms:play-services-tagmanager-v4-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzrm {

    @VisibleForTesting
    final Map<String, Object> zza;
    private final Context zzb;
    private final zzsb zzc;
    private final c zzd;
    private final Map<String, Object> zze;

    public zzrm(Context context) {
        HashMap hashMap = new HashMap();
        zzsb zzsbVar = new zzsb(context);
        t tVar = t.f23564i0;
        this.zza = new HashMap();
        this.zzb = context;
        this.zzd = tVar;
        this.zzc = zzsbVar;
        this.zze = hashMap;
    }
}
