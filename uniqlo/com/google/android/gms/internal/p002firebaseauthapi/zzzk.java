package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.r;
import pe.d;
import pe.o0;
import pe.z;
import qe.p;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzzk {
    private final zzaej zza;

    public zzzk(zzaej zzaejVar) {
        r.j(zzaejVar);
        this.zza = zzaejVar;
    }

    public final void zzb(String str, String str2, zzade zzadeVar) {
        r.f(str);
        r.f(str2);
        r.j(zzadeVar);
        zza(str, new zzabc(this, str2, zzadeVar));
    }

    public final void zzc(String str, String str2, zzade zzadeVar) {
        r.f(str);
        r.f(str2);
        r.j(zzadeVar);
        zza(str, new zzabf(this, str2, zzadeVar));
    }

    public final void zzd(String str, String str2, zzade zzadeVar) {
        r.f(str);
        r.j(zzadeVar);
        this.zza.zza(new zzagw(str, null, str2), new zzzx(this, zzadeVar));
    }

    public final void zze(String str, String str2, zzade zzadeVar) {
        r.f(str);
        r.j(zzadeVar);
        this.zza.zza(new zzafm(str, str2), new zzzv(this, zzadeVar));
    }

    public final void zzf(String str, zzade zzadeVar) {
        r.f(str);
        r.j(zzadeVar);
        zza(str, new zzaag(this, zzadeVar));
    }

    public static void zza(zzzk zzzkVar, zzaht zzahtVar, zzade zzadeVar, zzaem zzaemVar) {
        Status a10;
        if (zzahtVar.zzo()) {
            o0 zzb = zzahtVar.zzb();
            String zzc = zzahtVar.zzc();
            String zzj = zzahtVar.zzj();
            if (zzahtVar.zzm()) {
                a10 = new Status(17012, null, null, null);
            } else {
                a10 = p.a(zzahtVar.zzd());
            }
            zzadeVar.zza(new zzzi(a10, zzb, zzc, zzj));
            return;
        }
        zzzkVar.zza(new zzagl(zzahtVar.zzi(), zzahtVar.zze(), Long.valueOf(zzahtVar.zza()), "Bearer"), zzahtVar.zzh(), zzahtVar.zzg(), Boolean.valueOf(zzahtVar.zzn()), zzahtVar.zzb(), zzadeVar, zzaemVar);
    }

    public final void zzf(String str, String str2, zzade zzadeVar) {
        r.f(str);
        r.f(str2);
        r.j(zzadeVar);
        zza(str2, new zzaaj(this, str, zzadeVar));
    }

    private final void zzd(zzagg zzaggVar, zzade zzadeVar) {
        r.j(zzaggVar);
        r.j(zzadeVar);
        this.zza.zza(zzaggVar, new zzaay(this, zzadeVar));
    }

    public final void zzb(String str, zzade zzadeVar) {
        r.f(str);
        r.j(zzadeVar);
        this.zza.zza(new zzafz(str), new zzzn(this, zzadeVar));
    }

    public final void zzc(String str, zzade zzadeVar) {
        r.f(str);
        r.j(zzadeVar);
        zza(str, new zzaav(this, zzadeVar));
    }

    public final void zze(String str, zzade zzadeVar) {
        r.j(zzadeVar);
        this.zza.zza(new zzahg(str), new zzabb(this, zzadeVar));
    }

    public final void zzc(zzagg zzaggVar, zzade zzadeVar) {
        zzd(zzaggVar, zzadeVar);
    }

    public final void zzd(String str, zzade zzadeVar) {
        r.j(zzadeVar);
        this.zza.zza(str, new zzaaz(this, zzadeVar));
    }

    public final void zzb(zzagg zzaggVar, zzade zzadeVar) {
        r.f(zzaggVar.zzc());
        r.j(zzadeVar);
        this.zza.zza(zzaggVar, new zzzu(this, zzadeVar));
    }

    public final void zzb(String str, String str2, String str3, String str4, zzade zzadeVar) {
        r.f(str);
        r.f(str2);
        r.j(zzadeVar);
        this.zza.zza(new zzahy(str, str2, str3, str4), new zzzp(this, zzadeVar));
    }

    public static /* synthetic */ void zza(zzzk zzzkVar, zzade zzadeVar, zzahg zzahgVar, zzaem zzaemVar) {
        r.j(zzadeVar);
        r.j(zzahgVar);
        r.j(zzaemVar);
        zzzkVar.zza.zza(zzahgVar, new zzaad(zzzkVar, zzadeVar, zzaemVar));
    }

    public static /* synthetic */ void zza(zzzk zzzkVar, zzade zzadeVar, zzagl zzaglVar, zzahb zzahbVar, zzaem zzaemVar) {
        r.j(zzadeVar);
        r.j(zzaglVar);
        r.j(zzahbVar);
        r.j(zzaemVar);
        zzzkVar.zza.zza(new zzagc(zzaglVar.zzc()), new zzzq(zzzkVar, zzaemVar, zzadeVar, zzaglVar, zzahbVar));
    }

    public static /* synthetic */ void zza(zzzk zzzkVar, zzade zzadeVar, zzagl zzaglVar, zzage zzageVar, zzahb zzahbVar, zzaem zzaemVar) {
        r.j(zzadeVar);
        r.j(zzaglVar);
        r.j(zzageVar);
        r.j(zzahbVar);
        r.j(zzaemVar);
        zzzkVar.zza.zza(zzahbVar, new zzzt(zzzkVar, zzahbVar, zzageVar, zzadeVar, zzaglVar, zzaemVar));
    }

    public final void zza(String str, String str2, zzade zzadeVar) {
        r.f(str);
        r.j(zzadeVar);
        zzahb zzahbVar = new zzahb();
        zzahbVar.zze(str);
        zzahbVar.zzh(str2);
        this.zza.zza(zzahbVar, new zzabe(this, zzadeVar));
    }

    public final void zza(zzagw zzagwVar, zzade zzadeVar) {
        r.f(zzagwVar.zzb());
        r.j(zzadeVar);
        this.zza.zza(zzagwVar, new zzzz(this, zzadeVar));
    }

    public final void zza(String str, String str2, String str3, String str4, zzade zzadeVar) {
        r.f(str);
        r.f(str2);
        r.j(zzadeVar);
        this.zza.zza(new zzahg(str, str2, null, str3, str4, null), new zzzm(this, zzadeVar));
    }

    public final void zza(String str, zzade zzadeVar) {
        r.f(str);
        r.j(zzadeVar);
        zza(str, new zzaax(this, zzadeVar));
    }

    private final void zza(String str, zzael<zzagl> zzaelVar) {
        r.j(zzaelVar);
        r.f(str);
        zzagl zzb = zzagl.zzb(str);
        if (zzb.zzg()) {
            zzaelVar.zza((zzael<zzagl>) zzb);
        } else {
            this.zza.zza(new zzafz(zzb.zzd()), new zzabh(this, zzaelVar));
        }
    }

    public final void zza(zzafp zzafpVar, String str, zzade zzadeVar) {
        r.j(zzafpVar);
        r.j(zzadeVar);
        zza(str, new zzaap(this, zzafpVar, zzadeVar));
    }

    public final void zza(zzafr zzafrVar, zzade zzadeVar) {
        r.j(zzafrVar);
        r.j(zzadeVar);
        this.zza.zza(zzafrVar, new zzaar(this, zzadeVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzafn zzafnVar, zzade zzadeVar) {
        r.j(zzafnVar);
        r.j(zzadeVar);
        this.zza.zza(zzafnVar, new zzzr(this, zzadeVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzagl zzaglVar, String str, String str2, Boolean bool, o0 o0Var, zzade zzadeVar, zzaem zzaemVar) {
        r.j(zzaglVar);
        r.j(zzaemVar);
        r.j(zzadeVar);
        this.zza.zza(new zzagc(zzaglVar.zzc()), new zzzs(this, zzaemVar, str2, str, bool, o0Var, zzadeVar, zzaglVar));
    }

    public final void zza(zzagi zzagiVar, zzade zzadeVar) {
        r.j(zzagiVar);
        r.j(zzadeVar);
        this.zza.zza(zzagiVar, new zzaas(this, zzadeVar));
    }

    public final void zza(zzagj zzagjVar, zzade zzadeVar) {
        r.j(zzagjVar);
        r.j(zzadeVar);
        this.zza.zza(zzagjVar, new zzaat(this, zzadeVar));
    }

    public final void zza(String str, String str2, String str3, String str4, String str5, zzade zzadeVar) {
        r.f(str);
        r.f(str2);
        r.f(str3);
        r.j(zzadeVar);
        zza(str3, new zzaaa(this, str, str2, str4, str5, zzadeVar));
    }

    public final void zza(String str, zzahr zzahrVar, zzade zzadeVar) {
        r.f(str);
        r.j(zzahrVar);
        r.j(zzadeVar);
        zza(str, new zzaae(this, zzahrVar, zzadeVar));
    }

    public final void zza(String str, zzaia zzaiaVar, zzade zzadeVar) {
        r.f(str);
        r.j(zzaiaVar);
        r.j(zzadeVar);
        zza(str, new zzaac(this, zzaiaVar, zzadeVar));
    }

    public final void zza(zzagy zzagyVar, zzade zzadeVar) {
        this.zza.zza(zzagyVar, new zzaba(this, zzadeVar));
    }

    public final void zza(zzagg zzaggVar, zzade zzadeVar) {
        r.f(zzaggVar.zzd());
        r.j(zzadeVar);
        zzd(zzaggVar, zzadeVar);
    }

    public final void zza(zzagz zzagzVar, zzade zzadeVar) {
        r.f(zzagzVar.zzd());
        r.j(zzadeVar);
        this.zza.zza(zzagzVar, new zzzy(this, zzadeVar));
    }

    public final void zza(zzahr zzahrVar, zzade zzadeVar) {
        r.j(zzahrVar);
        r.j(zzadeVar);
        zzahrVar.zzb(true);
        this.zza.zza(zzahrVar, new zzaan(this, zzadeVar));
    }

    public final void zza(zzahw zzahwVar, zzade zzadeVar) {
        r.j(zzahwVar);
        r.j(zzadeVar);
        this.zza.zza(zzahwVar, new zzzw(this, zzadeVar));
    }

    public final void zza(d dVar, String str, zzade zzadeVar) {
        r.j(dVar);
        r.j(zzadeVar);
        if (dVar.f27403e) {
            zza(dVar.f27402d, new zzzo(this, dVar, str, zzadeVar));
        } else {
            zza(new zzafn(dVar, null, str), zzadeVar);
        }
    }

    public final void zza(zzaia zzaiaVar, zzade zzadeVar) {
        r.j(zzaiaVar);
        r.j(zzadeVar);
        this.zza.zza(zzaiaVar, new zzaab(this, zzadeVar));
    }

    public final void zza(zzahi zzahiVar, zzade zzadeVar) {
        r.j(zzahiVar);
        r.j(zzadeVar);
        this.zza.zza(zzahiVar, new zzaam(this, zzahiVar, zzadeVar));
    }

    public final void zza(zzahk zzahkVar, zzade zzadeVar) {
        r.j(zzahkVar);
        r.j(zzadeVar);
        this.zza.zza(zzahkVar, new zzaaq(this, zzadeVar));
    }

    public final void zza(String str, String str2, String str3, zzade zzadeVar) {
        r.f(str);
        r.f(str2);
        r.j(zzadeVar);
        zza(str, new zzaal(this, str2, str3, zzadeVar));
    }

    public final void zza(String str, z zVar, zzade zzadeVar) {
        r.f(str);
        r.j(zVar);
        r.j(zzadeVar);
        zza(str, new zzabd(this, zVar, zzadeVar));
    }
}
