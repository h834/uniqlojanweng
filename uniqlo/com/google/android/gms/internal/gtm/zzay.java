package com.google.android.gms.internal.gtm;

import a0.a;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import sa.p;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzay extends p<zzay> {
    private final Map<Integer, Double> zza = new HashMap(4);

    public final String toString() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<Integer, Double> entry : this.zza.entrySet()) {
            String valueOf = String.valueOf(entry.getKey());
            hashMap.put(a.n(new StringBuilder(valueOf.length() + 6), "metric", valueOf), entry.getValue());
        }
        return p.zza(hashMap);
    }

    @Override // sa.p
    public final /* bridge */ /* synthetic */ void zzc(zzay zzayVar) {
        zzayVar.zza.putAll(this.zza);
    }

    public final Map<Integer, Double> zzd() {
        return Collections.unmodifiableMap(this.zza);
    }
}
