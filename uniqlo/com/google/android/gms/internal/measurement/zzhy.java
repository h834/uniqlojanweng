package com.google.android.gms.internal.measurement;

import aj.t;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class zzhy {
    private final boolean zza;

    public zzhy(zzhx zzhxVar) {
        t.t(zzhxVar, "BuildInfo must be non-null");
        this.zza = !zzhxVar.zza();
    }

    public final boolean zza(String str) {
        t.t(str, "flagName must not be null");
        if (!this.zza) {
            return true;
        }
        return zzia.zza.get().b(str);
    }
}
