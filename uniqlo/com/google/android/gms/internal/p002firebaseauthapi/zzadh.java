package com.google.android.gms.internal.p002firebaseauthapi;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.r;
import fe.f;
import ib.a;
import java.util.concurrent.ScheduledExecutorService;
import pe.j;
import pe.o;
import pe.s;
import pe.v;
import pe.z;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzadh {
    private static final a zza = new a("FirebaseAuth", "FirebaseAuthFallback:");
    private final zzzk zzb;
    private final zzaew zzc;

    public zzadh(f fVar, ScheduledExecutorService scheduledExecutorService) {
        r.j(fVar);
        fVar.a();
        Context context = fVar.f13782a;
        r.j(context);
        this.zzb = new zzzk(new zzadv(fVar, zzads.zza()));
        this.zzc = new zzaew(context, scheduledExecutorService);
    }

    public final void zza(String str, String str2, zzadf zzadfVar) {
        r.f(str);
        r.j(zzadfVar);
        this.zzb.zza(str, str2, new zzade(zzadfVar, zza));
    }

    public final void zzb(String str, String str2, zzadf zzadfVar) {
        r.f(str);
        r.f(str2);
        r.j(zzadfVar);
        this.zzb.zzb(str, str2, new zzade(zzadfVar, zza));
    }

    public final void zzc(String str, String str2, zzadf zzadfVar) {
        r.f(str);
        r.f(str2);
        r.j(zzadfVar);
        this.zzb.zzc(str, str2, new zzade(zzadfVar, zza));
    }

    public final void zzd(String str, String str2, zzadf zzadfVar) {
        r.f(str);
        r.j(zzadfVar);
        this.zzb.zzd(str, str2, new zzade(zzadfVar, zza));
    }

    public final void zze(String str, String str2, zzadf zzadfVar) {
        r.f(str);
        this.zzb.zze(str, str2, new zzade(zzadfVar, zza));
    }

    public final void zzf(String str, String str2, zzadf zzadfVar) {
        r.f(str);
        r.f(str2);
        r.j(zzadfVar);
        this.zzb.zzf(str, str2, new zzade(zzadfVar, zza));
    }

    public final void zze(String str, zzadf zzadfVar) {
        r.f(str);
        r.j(zzadfVar);
        this.zzb.zzf(str, new zzade(zzadfVar, zza));
    }

    public final void zza(zzagw zzagwVar, zzadf zzadfVar) {
        r.j(zzagwVar);
        r.f(zzagwVar.zzb());
        r.j(zzadfVar);
        this.zzb.zza(zzagwVar, new zzade(zzadfVar, zza));
    }

    public final void zzd(String str, zzadf zzadfVar) {
        r.j(zzadfVar);
        this.zzb.zze(str, new zzade(zzadfVar, zza));
    }

    public final void zzb(String str, zzadf zzadfVar) {
        r.f(str);
        r.j(zzadfVar);
        this.zzb.zzb(str, new zzade(zzadfVar, zza));
    }

    public final void zzc(String str, zzadf zzadfVar) {
        r.f(str);
        r.j(zzadfVar);
        this.zzb.zzc(str, new zzade(zzadfVar, zza));
    }

    public final void zza(String str, String str2, String str3, String str4, zzadf zzadfVar) {
        r.f(str);
        r.f(str2);
        r.j(zzadfVar);
        this.zzb.zza(str, str2, str3, str4, new zzade(zzadfVar, zza));
    }

    public final void zzb(@NonNull zzagg zzaggVar, zzadf zzadfVar) {
        r.j(zzaggVar);
        r.f(zzaggVar.zzc());
        r.j(zzadfVar);
        this.zzb.zzb(zzaggVar, new zzade(zzadfVar, zza));
    }

    public final void zzc(zzagg zzaggVar, zzadf zzadfVar) {
        r.j(zzaggVar);
        this.zzb.zzc(zzaggVar, new zzade(zzadfVar, zza));
    }

    public final void zza(String str, zzadf zzadfVar) {
        r.f(str);
        r.j(zzadfVar);
        this.zzb.zza(str, new zzade(zzadfVar, zza));
    }

    public final void zzb(String str, String str2, String str3, String str4, zzadf zzadfVar) {
        r.f(str);
        r.f(str2);
        r.j(zzadfVar);
        this.zzb.zzb(str, str2, str3, str4, new zzade(zzadfVar, zza));
    }

    public final void zza(j jVar, String str, String str2, String str3, zzadf zzadfVar) {
        r.j(jVar);
        r.g("cachedTokenState should not be empty.", str);
        r.j(zzadfVar);
        if (!(jVar instanceof s)) {
            if (jVar instanceof v) {
                r.j(null);
                throw null;
            }
            throw new IllegalArgumentException("multiFactorAssertion must be either PhoneMultiFactorAssertion or TotpMultiFactorAssertion.");
        }
        throw null;
    }

    public final void zza(String str, j jVar, String str2, zzadf zzadfVar) {
        r.f(str);
        r.j(jVar);
        r.j(zzadfVar);
        if (!(jVar instanceof s)) {
            if (jVar instanceof v) {
                zzzk zzzkVar = this.zzb;
                r.f(null);
                r.f(null);
                zzzkVar.zza(zzafy.zza(str, null, str2, null), new zzade(zzadfVar, zza));
                return;
            }
            throw new IllegalArgumentException("multiFactorAssertion must be either PhoneMultiFactorAssertion or TotpMultiFactorAssertion.");
        }
        throw null;
    }

    public final void zza(zzagi zzagiVar, zzadf zzadfVar) {
        r.j(zzagiVar);
        this.zzb.zza(zzagiVar, new zzade(zzadfVar, zza));
    }

    public final void zza(zzagj zzagjVar, zzadf zzadfVar) {
        r.j(zzagjVar);
        this.zzb.zza(zzagjVar, new zzade(zzadfVar, zza));
    }

    public final void zza(String str, String str2, String str3, String str4, String str5, zzadf zzadfVar) {
        r.f(str);
        r.f(str2);
        r.f(str3);
        r.j(zzadfVar);
        this.zzb.zza(str, str2, str3, str4, str5, new zzade(zzadfVar, zza));
    }

    public final void zza(String str, zzahr zzahrVar, zzadf zzadfVar) {
        r.f(str);
        r.j(zzahrVar);
        r.j(zzadfVar);
        this.zzb.zza(str, zzahrVar, new zzade(zzadfVar, zza));
    }

    public final void zza(zzagp zzagpVar, zzadf zzadfVar) {
        r.j(zzadfVar);
        r.j(zzagpVar);
        String zzb = zzagpVar.zzb();
        r.f(zzb);
        this.zzb.zza(zzb, zzagpVar.zza(), new zzade(zzadfVar, zza));
    }

    public final void zza(zzagy zzagyVar, zzadf zzadfVar) {
        r.j(zzagyVar);
        this.zzb.zza(zzagyVar, new zzade(zzadfVar, zza));
    }

    public final void zza(@NonNull zzagg zzaggVar, zzadf zzadfVar) {
        r.j(zzaggVar);
        r.f(zzaggVar.zzd());
        r.j(zzadfVar);
        this.zzb.zza(zzaggVar, new zzade(zzadfVar, zza));
    }

    public final void zza(zzagz zzagzVar, zzadf zzadfVar) {
        r.j(zzadfVar);
        r.j(zzagzVar);
        String zzd = zzagzVar.zzd();
        zzade zzadeVar = new zzade(zzadfVar, zza);
        if (this.zzc.zzd(zzd)) {
            if (zzagzVar.zze()) {
                this.zzc.zzc(zzd);
            } else {
                this.zzc.zzb(zzadeVar, zzd);
                return;
            }
        }
        long zzb = zzagzVar.zzb();
        boolean zzf = zzagzVar.zzf();
        if (zza(zzb, zzf)) {
            zzagzVar.zza(new zzafg(this.zzc.zzb()));
        }
        this.zzc.zza(zzd, zzadeVar, zzb, zzf);
        this.zzb.zza(zzagzVar, this.zzc.zza(zzadeVar, zzd));
    }

    public final void zza(zzahd zzahdVar, zzadf zzadfVar) {
        r.j(zzahdVar);
        r.j(zzadfVar);
        this.zzb.zzd(zzahdVar.zza(), new zzade(zzadfVar, zza));
    }

    public final void zza(zzahr zzahrVar, zzadf zzadfVar) {
        r.j(zzahrVar);
        r.j(zzadfVar);
        this.zzb.zza(zzahrVar, new zzade(zzadfVar, zza));
    }

    public final void zza(zzahw zzahwVar, zzadf zzadfVar) {
        r.j(zzahwVar);
        r.j(zzadfVar);
        this.zzb.zza(zzahwVar, new zzade(zzadfVar, zza));
    }

    public final void zza(zzafn zzafnVar, zzadf zzadfVar) {
        r.j(zzadfVar);
        r.j(zzafnVar.zzb());
        this.zzb.zza(zzafnVar.zzb(), zzafnVar.zzc(), new zzade(zzadfVar, zza));
    }

    public final void zza(zzzg zzzgVar, zzadf zzadfVar) {
        r.j(zzadfVar);
        r.j(zzzgVar);
        o zza2 = zzzgVar.zza();
        r.j(zza2);
        this.zzb.zza(zzaeq.zza(zza2), new zzade(zzadfVar, zza));
    }

    public final void zza(String str, String str2, String str3, long j10, boolean z10, boolean z11, String str4, String str5, String str6, boolean z12, zzadf zzadfVar) {
        r.g("idToken should not be empty.", str);
        r.j(zzadfVar);
        zzade zzadeVar = new zzade(zzadfVar, zza);
        if (this.zzc.zzd(str2)) {
            if (z10) {
                this.zzc.zzc(str2);
            } else {
                this.zzc.zzb(zzadeVar, str2);
                return;
            }
        }
        zzahm zza2 = zzahm.zza(str, str2, str3, str4, str5, str6, null);
        if (zza(j10, z12)) {
            zza2.zza(new zzafg(this.zzc.zzb()));
        }
        this.zzc.zza(str2, zzadeVar, j10, z12);
        this.zzb.zza(zza2, this.zzc.zza(zzadeVar, str2));
    }

    public final void zza(zzzj zzzjVar, zzadf zzadfVar) {
        r.j(zzzjVar);
        r.j(zzadfVar);
        String str = zzzjVar.zzb().f27449d;
        zzade zzadeVar = new zzade(zzadfVar, zza);
        if (this.zzc.zzd(str)) {
            if (zzzjVar.zzh()) {
                this.zzc.zzc(str);
            } else {
                this.zzc.zzb(zzadeVar, str);
                return;
            }
        }
        long zza2 = zzzjVar.zza();
        boolean zzi = zzzjVar.zzi();
        zzahk zza3 = zzahk.zza(zzzjVar.zze(), zzzjVar.zzb().f27446a, zzzjVar.zzb().f27449d, zzzjVar.zzd(), zzzjVar.zzg(), zzzjVar.zzf(), zzzjVar.zzc());
        if (zza(zza2, zzi)) {
            zza3.zza(new zzafg(this.zzc.zzb()));
        }
        this.zzc.zza(str, zzadeVar, zza2, zzi);
        this.zzb.zza(zza3, this.zzc.zza(zzadeVar, str));
    }

    public final void zza(zzaho zzahoVar, zzadf zzadfVar) {
        r.j(zzadfVar);
        this.zzb.zza(zzahoVar, new zzade(zzadfVar, zza));
    }

    public final void zza(String str, String str2, String str3, zzadf zzadfVar) {
        r.g("cachedTokenState should not be empty.", str);
        r.g("uid should not be empty.", str2);
        r.j(zzadfVar);
        this.zzb.zza(str, str2, str3, new zzade(zzadfVar, zza));
    }

    public final void zza(String str, z zVar, zzadf zzadfVar) {
        r.f(str);
        r.j(zVar);
        r.j(zzadfVar);
        this.zzb.zza(str, zVar, new zzade(zzadfVar, zza));
    }

    private static boolean zza(long j10, boolean z10) {
        if (j10 > 0 && z10) {
            return true;
        }
        zza.f("App hash will not be appended to the request.", new Object[0]);
        return false;
    }
}
