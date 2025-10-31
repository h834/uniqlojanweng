package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.tasks.TaskCompletionSource;
import pe.d;
import pe.f;
import qe.g;
import qe.g1;
import qe.v0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzabw extends zzady<Object, v0> {
    private final d zzu;

    public zzabw(d dVar) {
        super(2);
        if (dVar != null) {
            this.zzu = dVar;
            return;
        }
        throw new NullPointerException("credential cannot be null");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaek
    public final String zza() {
        return "linkEmailAuthCredential";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzady
    public final void zzb() {
        g zza = zzabj.zza(this.zzc, this.zzk);
        ((v0) this.zze).a(this.zzj, zza);
        zzb(new g1(zza));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaek
    public final void zza(TaskCompletionSource taskCompletionSource, zzadh zzadhVar) {
        this.zzg = new zzaef(this, taskCompletionSource);
        d dVar = this.zzu;
        f fVar = this.zzd;
        dVar.getClass();
        dVar.f27402d = fVar.zze();
        dVar.f27403e = true;
        zzadhVar.zza(new zzafn(dVar, null, null), this.zzb);
    }
}
