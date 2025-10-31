package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.tasks.TaskCompletionSource;
import pe.f;
import pe.j;
import qe.g;
import qe.g1;
import qe.v0;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
final class zzabr extends zzady<Object, v0> {
    private final j zzu;
    private final String zzv;
    private final String zzw;

    public zzabr(j jVar, String str, String str2) {
        super(2);
        r.j(jVar);
        this.zzu = jVar;
        r.f(str);
        this.zzv = str;
        this.zzw = str2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaek
    public final String zza() {
        return "finalizeMfaSignIn";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzady
    public final void zzb() {
        g zza = zzabj.zza(this.zzc, this.zzk);
        f fVar = this.zzd;
        if (fVar != null && !fVar.a0().equalsIgnoreCase(zza.f28363b.f28383a)) {
            zza(new Status(17024, null, null, null));
        } else {
            ((v0) this.zze).a(this.zzj, zza);
            zzb(new g1(zza));
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaek
    public final void zza(TaskCompletionSource taskCompletionSource, zzadh zzadhVar) {
        this.zzg = new zzaef(this, taskCompletionSource);
        zzadhVar.zza(this.zzv, this.zzu, this.zzw, this.zzb);
    }
}
