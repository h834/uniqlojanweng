package com.google.android.gms.internal.gtm;

import android.os.SystemClock;
import com.google.android.gms.common.internal.r;
import mb.c;
import mp.t;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzfo {
    private final c zza;
    private long zzb;

    public zzfo(c cVar) {
        r.j(cVar);
        this.zza = cVar;
    }

    public final void zza() {
        this.zzb = 0L;
    }

    public final void zzb() {
        ((t) this.zza).getClass();
        this.zzb = SystemClock.elapsedRealtime();
    }

    public final boolean zzc(long j10) {
        if (this.zzb == 0) {
            return true;
        }
        ((t) this.zza).getClass();
        if (SystemClock.elapsedRealtime() - this.zzb > j10) {
            return true;
        }
        return false;
    }

    public zzfo(c cVar, long j10) {
        r.j(cVar);
        this.zza = cVar;
        this.zzb = j10;
    }
}
