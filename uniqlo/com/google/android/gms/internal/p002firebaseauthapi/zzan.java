package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzan<E> extends zzaf<E> {
    private final zzal<E> zza;

    public zzan(zzal<E> zzalVar, int i10) {
        super(zzalVar.size(), i10);
        this.zza = zzalVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaf
    public final E zza(int i10) {
        return this.zza.get(i10);
    }
}
