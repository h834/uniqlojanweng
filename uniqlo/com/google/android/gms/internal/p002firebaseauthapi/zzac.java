package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzac implements zzad {
    private final /* synthetic */ zzn zza;

    public zzac(zzn zznVar) {
        this.zza = zznVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzad
    public final /* synthetic */ Iterator zza(zzx zzxVar, CharSequence charSequence) {
        return new zzab(this, zzxVar, charSequence, this.zza.zza(charSequence));
    }
}
