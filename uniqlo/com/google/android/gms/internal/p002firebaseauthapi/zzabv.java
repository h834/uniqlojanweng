package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.r;
import com.google.android.gms.tasks.TaskCompletionSource;
import pe.d;
import qe.g;
import qe.g1;
import qe.v0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzabv extends zzady<Object, v0> {
    private final d zzu;
    private final String zzv;

    public zzabv(d dVar, String str) {
        super(2);
        if (dVar != null) {
            this.zzu = dVar;
            r.g("email cannot be null", dVar.f27399a);
            r.g("password cannot be null", dVar.f27400b);
            this.zzv = str;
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
        String str = dVar.f27399a;
        String str2 = dVar.f27400b;
        r.f(str2);
        zzadhVar.zza(str, str2, this.zzd.zze(), this.zzd.Z(), this.zzv, this.zzb);
    }
}
