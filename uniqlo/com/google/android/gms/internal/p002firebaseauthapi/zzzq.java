package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzzq implements zzael<zzagb> {
    private final /* synthetic */ zzaem zza;
    private final /* synthetic */ zzade zzb;
    private final /* synthetic */ zzagl zzc;
    private final /* synthetic */ zzahb zzd;
    private final /* synthetic */ zzzk zze;

    public zzzq(zzzk zzzkVar, zzaem zzaemVar, zzade zzadeVar, zzagl zzaglVar, zzahb zzahbVar) {
        this.zza = zzaemVar;
        this.zzb = zzadeVar;
        this.zzc = zzaglVar;
        this.zzd = zzahbVar;
        this.zze = zzzkVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(String str) {
        this.zza.zza(str);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzael
    public final /* synthetic */ void zza(zzagb zzagbVar) {
        List<zzage> zza = zzagbVar.zza();
        if (zza != null && !zza.isEmpty()) {
            zzzk.zza(this.zze, this.zzb, this.zzc, zza.get(0), this.zzd, this.zza);
        } else {
            this.zza.zza("No users");
        }
    }
}
