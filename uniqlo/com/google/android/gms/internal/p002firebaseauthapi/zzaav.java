package com.google.android.gms.internal.p002firebaseauthapi;

import qe.p;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzaav implements zzael<zzagl> {
    private final /* synthetic */ zzade zza;
    private final /* synthetic */ zzzk zzb;

    public zzaav(zzzk zzzkVar, zzade zzadeVar) {
        this.zza = zzadeVar;
        this.zzb = zzzkVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(String str) {
        this.zza.zza(p.a(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzael
    public final /* synthetic */ void zza(zzagl zzaglVar) {
        zzaej zzaejVar;
        zzagl zzaglVar2 = zzaglVar;
        zzagc zzagcVar = new zzagc(zzaglVar2.zzc());
        zzaejVar = this.zzb.zza;
        zzaejVar.zza(zzagcVar, new zzaau(this, this, this.zza, zzaglVar2));
    }
}
