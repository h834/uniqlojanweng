package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import pe.c;
import pe.f;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzaef<ResultT, CallbackT> implements zzadw<ResultT> {
    private final zzady<ResultT, CallbackT> zza;
    private final TaskCompletionSource<ResultT> zzb;

    public zzaef(zzady<ResultT, CallbackT> zzadyVar, TaskCompletionSource<ResultT> taskCompletionSource) {
        this.zza = zzadyVar;
        this.zzb = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzadw
    public final void zza(ResultT resultt, Status status) {
        f fVar;
        r.k(this.zzb, "completion source cannot be null");
        if (status != null) {
            zzady<ResultT, CallbackT> zzadyVar = this.zza;
            if (zzadyVar.zzq != null) {
                TaskCompletionSource<ResultT> taskCompletionSource = this.zzb;
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(zzadyVar.zzc);
                zzady<ResultT, CallbackT> zzadyVar2 = this.zza;
                zzzl zzzlVar = zzadyVar2.zzq;
                if (!"reauthenticateWithCredential".equals(zzadyVar2.zza()) && !"reauthenticateWithCredentialWithData".equals(this.zza.zza())) {
                    fVar = null;
                } else {
                    fVar = this.zza.zzd;
                }
                taskCompletionSource.setException(zzadg.zza(firebaseAuth, zzzlVar, fVar));
                return;
            }
            c cVar = zzadyVar.zzn;
            if (cVar != null) {
                this.zzb.setException(zzadg.zza(status, cVar, zzadyVar.zzo, zzadyVar.zzp));
                return;
            } else {
                this.zzb.setException(zzadg.zza(status));
                return;
            }
        }
        this.zzb.setResult(resultt);
    }
}
