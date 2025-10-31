package com.google.android.gms.internal.p002firebaseauthapi;

import pe.q;
import pe.r;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
final class zzadz implements zzaeg {
    private final /* synthetic */ String zza;

    public zzadz(zzaea zzaeaVar, String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeg
    public final void zza(r rVar, Object... objArr) {
        rVar.onCodeSent(this.zza, new q());
    }
}
