package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import pe.d;
import qe.g;
import qe.g1;
import qe.v0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzaca extends zzady<Object, v0> {
    private final zzafn zzu;

    public zzaca(d dVar, String str) {
        super(2);
        if (dVar != null) {
            this.zzu = new zzafn(dVar, null, str);
            return;
        }
        throw new NullPointerException("credential cannot be null or empty");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaek
    public final String zza() {
        return "reauthenticateWithEmailLinkWithData";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzady
    public final void zzb() {
        g zza = zzabj.zza(this.zzc, this.zzk);
        if (this.zzd.a0().equalsIgnoreCase(zza.f28363b.f28383a)) {
            ((v0) this.zze).a(this.zzj, zza);
            zzb(new g1(zza));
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
