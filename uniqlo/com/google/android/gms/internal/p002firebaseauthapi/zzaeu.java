package com.google.android.gms.internal.p002firebaseauthapi;

import androidx.annotation.NonNull;
import com.google.firebase.FirebaseException;
import pe.o;
import pe.q;
import pe.r;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzaeu extends r {
    private final /* synthetic */ r zza;
    private final /* synthetic */ String zzb;

    public zzaeu(r rVar, String str) {
        this.zza = rVar;
        this.zzb = str;
    }

    @Override // pe.r
    public final void onCodeAutoRetrievalTimeOut(@NonNull String str) {
        zzaer.zza.remove(this.zzb);
        this.zza.onCodeAutoRetrievalTimeOut(str);
    }

    @Override // pe.r
    public final void onCodeSent(@NonNull String str, @NonNull q qVar) {
        this.zza.onCodeSent(str, qVar);
    }

    @Override // pe.r
    public final void onVerificationCompleted(@NonNull o oVar) {
        zzaer.zza.remove(this.zzb);
        this.zza.onVerificationCompleted(oVar);
    }

    @Override // pe.r
    public final void onVerificationFailed(@NonNull FirebaseException firebaseException) {
        zzaer.zza.remove(this.zzb);
        this.zza.onVerificationFailed(firebaseException);
    }
}
