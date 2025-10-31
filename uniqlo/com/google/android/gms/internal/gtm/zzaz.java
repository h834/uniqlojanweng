package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.r;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import sa.p;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzaz extends p<zzaz> {
    private final Map<String, Object> zza = new HashMap();

    public final String toString() {
        return p.zza(this.zza);
    }

    @Override // sa.p
    public final /* bridge */ /* synthetic */ void zzc(zzaz zzazVar) {
        zzaz zzazVar2 = zzazVar;
        r.j(zzazVar2);
        zzazVar2.zza.putAll(this.zza);
    }

    public final Map<String, Object> zzd() {
        return Collections.unmodifiableMap(this.zza);
    }

    public final void zze(String str, String str2) {
        r.f(str);
        if (str != null && str.startsWith("&")) {
            str = str.substring(1);
        }
        r.g("Name can not be empty or \"&\"", str);
        this.zza.put(str, str2);
    }
}
