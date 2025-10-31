package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import pe.o;
import qe.g;
import qe.v0;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
final class zzacf extends zzady<Void, v0> {
    private final zzzg zzu;

    public zzacf(o oVar, String str) {
        super(2);
        if (oVar != null) {
            oVar.f27415d = false;
            this.zzu = new zzzg(oVar, str);
            return;
        }
        throw new NullPointerException("credential cannot be null");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaek
    public final String zza() {
        return "reauthenticateWithPhoneCredential";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzady
    public final void zzb() {
        g zza = zzabj.zza(this.zzc, this.zzk);
        if (this.zzd.a0().equalsIgnoreCase(zza.f28363b.f28383a)) {
            ((v0) this.zze).a(this.zzj, zza);
            zzb(null);
        } else {
            zza(new Status(17024, null, null, null));
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaek
    public final void zza(TaskCompletionSource taskCompletionSource, zzadh zzadhVar) {
        this.zzg = new zzaef(this, taskCompletionSource);
        zzadhVar.zza(this.zzu, this.zzb);
    }
}
