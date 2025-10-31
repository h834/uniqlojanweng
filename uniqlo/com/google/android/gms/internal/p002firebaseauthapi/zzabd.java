package com.google.android.gms.internal.p002firebaseauthapi;

import pe.z;
import qe.p;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzabd implements zzael<zzagl> {
    private final /* synthetic */ z zza;
    private final /* synthetic */ zzade zzb;
    private final /* synthetic */ zzzk zzc;

    public zzabd(zzzk zzzkVar, z zVar, zzade zzadeVar) {
        this.zza = zVar;
        this.zzb = zzadeVar;
        this.zzc = zzzkVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(String str) {
        this.zzb.zza(p.a(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzael
    public final void zza(zzagl zzaglVar) {
        zzagl zzaglVar2 = zzaglVar;
        zzahb zzahbVar = new zzahb();
        zzahbVar.zzd(zzaglVar2.zzc());
        z zVar = this.zza;
        if (zVar.f27460c || zVar.f27458a != null) {
            zzahbVar.zzb(zVar.f27458a);
        }
        z zVar2 = this.zza;
        if (zVar2.f27461d || zVar2.f27462e != null) {
            zzahbVar.zzg(zVar2.f27459b);
        }
        zzzk.zza(this.zzc, this.zzb, zzaglVar2, zzahbVar, this);
    }
}
