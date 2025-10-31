package com.google.android.gms.internal.gtm;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.internal.r;
import java.util.ArrayList;
import java.util.Iterator;
import mb.c;
import mp.t;
import sa.a;
import sa.v;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzbv {
    private static volatile zzbv zza;
    private final Context zzb;
    private final Context zzc;
    private final c zzd;
    private final zzct zze;
    private final zzfb zzf;
    private final v zzg;
    private final zzbq zzh;
    private final zzcy zzi;
    private final zzft zzj;
    private final zzfh zzk;
    private final a zzl;
    private final zzcn zzm;
    private final zzbi zzn;
    private final zzcf zzo;
    private final zzcx zzp;

    public zzbv(zzbw zzbwVar) {
        Context zza2 = zzbwVar.zza();
        r.k(zza2, "Application context can't be null");
        Context zzb = zzbwVar.zzb();
        r.j(zzb);
        this.zzb = zza2;
        this.zzc = zzb;
        this.zzd = t.f23564i0;
        this.zze = new zzct(this);
        zzfb zzfbVar = new zzfb(this);
        zzfbVar.zzX();
        this.zzf = zzfbVar;
        zzfb zzm = zzm();
        String str = zzbt.zza;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 134);
        sb2.append("Google Analytics ");
        sb2.append(str);
        sb2.append(" is starting up. To enable debug logging on a device run:\n  adb shell setprop log.tag.GAv4 DEBUG\n  adb logcat -s GAv4");
        zzm.zzM(sb2.toString());
        zzfh zzfhVar = new zzfh(this);
        zzfhVar.zzX();
        this.zzk = zzfhVar;
        zzft zzftVar = new zzft(this);
        zzftVar.zzX();
        this.zzj = zzftVar;
        zzbq zzbqVar = new zzbq(this, zzbwVar);
        zzcn zzcnVar = new zzcn(this);
        zzbi zzbiVar = new zzbi(this);
        zzcf zzcfVar = new zzcf(this);
        zzcx zzcxVar = new zzcx(this);
        if (v.f30679f == null) {
            synchronized (v.class) {
                if (v.f30679f == null) {
                    v.f30679f = new v(zza2);
                }
            }
        }
        v vVar = v.f30679f;
        vVar.f30684e = new zzbu(this);
        this.zzg = vVar;
        a aVar = new a(this);
        zzcnVar.zzX();
        this.zzm = zzcnVar;
        zzbiVar.zzX();
        this.zzn = zzbiVar;
        zzcfVar.zzX();
        this.zzo = zzcfVar;
        zzcxVar.zzX();
        this.zzp = zzcxVar;
        zzcy zzcyVar = new zzcy(this);
        zzcyVar.zzX();
        this.zzi = zzcyVar;
        zzbqVar.zzX();
        this.zzh = zzbqVar;
        zzft zzq = aVar.f30655d.zzq();
        zzq.zzf();
        if (zzq.zze()) {
            aVar.f30642i = zzq.zzc();
        }
        zzq.zzf();
        aVar.f30640f = true;
        this.zzl = aVar;
        zzbqVar.zzm();
    }

    public static zzbv zzg(Context context) {
        r.j(context);
        if (zza == null) {
            synchronized (zzbv.class) {
                if (zza == null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    zzbv zzbvVar = new zzbv(new zzbw(context));
                    zza = zzbvVar;
                    ArrayList arrayList = a.f30639j;
                    synchronized (a.class) {
                        try {
                            ArrayList arrayList2 = a.f30639j;
                            if (arrayList2 != null) {
                                Iterator it = arrayList2.iterator();
                                while (it.hasNext()) {
                                    ((Runnable) it.next()).run();
                                }
                                a.f30639j = null;
                            }
                        } finally {
                        }
                    }
                    long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                    long longValue = zzeu.zzQ.zzb().longValue();
                    if (elapsedRealtime2 > longValue) {
                        zzbvVar.zzm().zzT("Slow initialization (ms)", Long.valueOf(elapsedRealtime2), Long.valueOf(longValue));
                    }
                }
            }
        }
        return zza;
    }

    private static final void zzs(zzbs zzbsVar) {
        if (zzbsVar != null) {
            r.a("Analytics service not initialized", zzbsVar.zzY());
            return;
        }
        throw new NullPointerException("Analytics service not created/initialized");
    }

    public final Context zza() {
        return this.zzb;
    }

    public final Context zzb() {
        return this.zzc;
    }

    public final a zzc() {
        r.j(this.zzl);
        r.a("Analytics instance not initialized", this.zzl.f30640f);
        return this.zzl;
    }

    public final v zzd() {
        r.j(this.zzg);
        return this.zzg;
    }

    public final zzbi zze() {
        zzs(this.zzn);
        return this.zzn;
    }

    public final zzbq zzf() {
        zzs(this.zzh);
        return this.zzh;
    }

    public final zzcf zzh() {
        zzs(this.zzo);
        return this.zzo;
    }

    public final zzcn zzi() {
        zzs(this.zzm);
        return this.zzm;
    }

    public final zzct zzj() {
        return this.zze;
    }

    public final zzcx zzk() {
        return this.zzp;
    }

    public final zzcy zzl() {
        zzs(this.zzi);
        return this.zzi;
    }

    public final zzfb zzm() {
        zzs(this.zzf);
        return this.zzf;
    }

    public final zzfb zzn() {
        return this.zzf;
    }

    public final zzfh zzo() {
        zzs(this.zzk);
        return this.zzk;
    }

    public final zzfh zzp() {
        zzfh zzfhVar = this.zzk;
        if (zzfhVar != null && zzfhVar.zzY()) {
            return this.zzk;
        }
        return null;
    }

    public final zzft zzq() {
        zzs(this.zzj);
        return this.zzj;
    }

    public final c zzr() {
        return this.zzd;
    }
}
