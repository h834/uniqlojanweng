package com.google.android.gms.internal.p002firebaseauthapi;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.tasks.TaskCompletionSource;
import pe.a;
import qe.v0;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
final class zzaci extends zzady<Void, v0> {

    @NonNull
    private final zzagg zzu;
    private final String zzv;

    public zzaci(String str, a aVar, String str2, String str3, String str4) {
        super(4);
        r.g("email cannot be null or empty", str);
        zzagg zzaggVar = new zzagg(aVar.f27388q);
        this.zzu = zzaggVar;
        zzaggVar.zzb(str);
        zzaggVar.zza(aVar);
        zzaggVar.zzc(str2);
        zzaggVar.zza(str3);
        this.zzv = str4;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaek
    public final String zza() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzady
    public final void zzb() {
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaek
    public final void zza(TaskCompletionSource taskCompletionSource, zzadh zzadhVar) {
        this.zzg = new zzaef(this, taskCompletionSource);
        zzadhVar.zzb(this.zzu, this.zzb);
    }
}
