package com.google.android.gms.internal.p002firebaseauthapi;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.tasks.TaskCompletionSource;
import qe.g;
import qe.g1;
import qe.v0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzacc extends zzady<Object, v0> {

    @NonNull
    private final String zzu;

    @NonNull
    private final String zzv;
    private final String zzw;
    private final String zzx;

    public zzacc(String str, String str2, String str3, String str4) {
        super(2);
        r.g("email cannot be null or empty", str);
        r.g("password cannot be null or empty", str2);
        this.zzu = str;
        this.zzv = str2;
        this.zzw = str3;
        this.zzx = str4;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaek
    public final String zza() {
        return "reauthenticateWithEmailPasswordWithData";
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
        zzadhVar.zzb(this.zzu, this.zzv, this.zzw, this.zzx, this.zzb);
    }
}
