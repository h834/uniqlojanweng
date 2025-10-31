package com.google.android.gms.internal.gtm;

import android.os.Handler;
import com.google.android.gms.common.internal.r;
import mp.t;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public abstract class zzcw {
    private static volatile Handler zza;
    private final zzbv zzb;
    private final Runnable zzc;
    private volatile long zzd;

    public zzcw(zzbv zzbvVar) {
        r.j(zzbvVar);
        this.zzb = zzbvVar;
        this.zzc = new zzcv(this);
    }

    private final Handler zzi() {
        Handler handler;
        if (zza != null) {
            return zza;
        }
        synchronized (zzcw.class) {
            if (zza == null) {
                zza = new zzga(this.zzb.zza().getMainLooper());
            }
            handler = zza;
        }
        return handler;
    }

    public abstract void zza();

    public final long zzb() {
        if (this.zzd == 0) {
            return 0L;
        }
        ((t) this.zzb.zzr()).getClass();
        return Math.abs(System.currentTimeMillis() - this.zzd);
    }

    public final void zze(long j10) {
        if (!zzh()) {
            return;
        }
        long j11 = 0;
        if (j10 < 0) {
            zzf();
            return;
        }
        ((t) this.zzb.zzr()).getClass();
        long abs = j10 - Math.abs(System.currentTimeMillis() - this.zzd);
        if (abs >= 0) {
            j11 = abs;
        }
        zzi().removeCallbacks(this.zzc);
        if (!zzi().postDelayed(this.zzc, j11)) {
            this.zzb.zzm().zzK("Failed to adjust delayed post. time", Long.valueOf(j11));
        }
    }

    public final void zzf() {
        this.zzd = 0L;
        zzi().removeCallbacks(this.zzc);
    }

    public final void zzg(long j10) {
        zzf();
        if (j10 >= 0) {
            ((t) this.zzb.zzr()).getClass();
            this.zzd = System.currentTimeMillis();
            if (!zzi().postDelayed(this.zzc, j10)) {
                this.zzb.zzm().zzK("Failed to schedule delayed post. time", Long.valueOf(j10));
            }
        }
    }

    public final boolean zzh() {
        if (this.zzd != 0) {
            return true;
        }
        return false;
    }
}
