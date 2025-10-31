package com.google.android.gms.internal.gtm;

import a0.a;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import sa.p;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzax extends p<zzax> {
    private final Map<Integer, String> zza = new HashMap(4);

    public final String toString() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<Integer, String> entry : this.zza.entrySet()) {
            String valueOf = String.valueOf(entry.getKey());
            hashMap.put(a.n(new StringBuilder(valueOf.length() + 9), "dimension", valueOf), entry.getValue());
        }
        return p.zza(hashMap);
    }

    @Override // sa.p
    public final /* bridge */ /* synthetic */ void zzc(zzax zzaxVar) {
        zzaxVar.zza.putAll(this.zza);
    }

    public final Map<Integer, String> zzd() {
        return Collections.unmodifiableMap(this.zza);
    }
}
