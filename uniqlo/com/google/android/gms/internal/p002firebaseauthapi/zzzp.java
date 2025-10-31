package com.google.android.gms.internal.p002firebaseauthapi;

import qe.p;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzzp implements zzael<zzahx> {
    private final /* synthetic */ zzade zza;
    private final /* synthetic */ zzzk zzb;

    public zzzp(zzzk zzzkVar, zzade zzadeVar) {
        this.zza = zzadeVar;
        this.zzb = zzzkVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(String str) {
        this.zza.zza(p.a(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzael
    public final /* synthetic */ void zza(zzahx zzahxVar) {
        zzahx zzahxVar2 = zzahxVar;
        if (zzahxVar2.zzf()) {
            this.zza.zza(new zzzl(zzahxVar2.zzc(), zzahxVar2.zze(), null));
        } else {
            this.zzb.zza(new zzagl(zzahxVar2.zzd(), zzahxVar2.zzb(), Long.valueOf(zzahxVar2.zza()), "Bearer"), null, null, Boolean.FALSE, null, this.zza, this);
        }
    }
}
