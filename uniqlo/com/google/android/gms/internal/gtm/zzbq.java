package com.google.android.gms.internal.gtm;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.internal.r;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import sa.v;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzbq extends zzbs {
    private final zzck zza;

    public zzbq(zzbv zzbvVar, zzbw zzbwVar) {
        super(zzbvVar);
        r.j(zzbwVar);
        this.zza = new zzck(zzbvVar, zzbwVar);
    }

    public final long zza(zzbx zzbxVar) {
        zzW();
        r.j(zzbxVar);
        v.b();
        long zzb = this.zza.zzb(zzbxVar, true);
        if (zzb == 0) {
            this.zza.zzk(zzbxVar);
        }
        return zzb;
    }

    public final void zzc() {
        zzW();
        Context zzo = zzo();
        if (zzfi.zza(zzo) && zzfn.zzh(zzo)) {
            Intent intent = new Intent("com.google.android.gms.analytics.ANALYTICS_DISPATCH");
            intent.setComponent(new ComponentName(zzo, "com.google.android.gms.analytics.AnalyticsService"));
            zzo.startService(intent);
            return;
        }
        zze(null);
    }

    @Override // com.google.android.gms.internal.gtm.zzbs
    public final void zzd() {
        this.zza.zzX();
    }

    public final void zze(zzcz zzczVar) {
        zzW();
        v zzq = zzq();
        zzbo zzboVar = new zzbo(this, zzczVar);
        zzq.getClass();
        zzq.f30682c.submit(zzboVar);
    }

    public final void zzf(String str, Runnable runnable) {
        r.g("campaign param can't be empty", str);
        v zzq = zzq();
        zzbk zzbkVar = new zzbk(this, str, runnable);
        zzq.getClass();
        zzq.f30682c.submit(zzbkVar);
    }

    public final void zzg() {
        zzW();
        zzE();
        v zzq = zzq();
        zzbn zzbnVar = new zzbn(this);
        zzq.getClass();
        zzq.f30682c.submit(zzbnVar);
    }

    public final void zzh(zzex zzexVar) {
        r.j(zzexVar);
        zzW();
        zzG("Hit delivery requested", zzexVar);
        v zzq = zzq();
        zzbm zzbmVar = new zzbm(this, zzexVar);
        zzq.getClass();
        zzq.f30682c.submit(zzbmVar);
    }

    public final void zzi() {
        v.b();
        this.zza.zzl();
    }

    public final void zzj() {
        v.b();
        this.zza.zzm();
    }

    public final void zzk() {
        zzW();
        v.b();
        zzck zzckVar = this.zza;
        v.b();
        zzckVar.zzW();
        zzckVar.zzO("Service disconnected");
    }

    public final void zzl(int i10) {
        zzW();
        zzG("setLocalDispatchPeriod (sec)", Integer.valueOf(i10));
        v zzq = zzq();
        zzbl zzblVar = new zzbl(this, i10);
        zzq.getClass();
        zzq.f30682c.submit(zzblVar);
    }

    public final void zzm() {
        this.zza.zzaa();
    }

    public final boolean zzn() {
        zzW();
        try {
            zzq().a(new zzbp(this)).get(4L, TimeUnit.SECONDS);
            return true;
        } catch (InterruptedException e10) {
            zzS("syncDispatchLocalHits interrupted", e10);
            return false;
        } catch (ExecutionException e11) {
            zzK("syncDispatchLocalHits failed", e11);
            return false;
        } catch (TimeoutException e12) {
            zzS("syncDispatchLocalHits timed out", e12);
            return false;
        }
    }
}
