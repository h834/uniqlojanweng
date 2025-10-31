package com.google.android.gms.internal.p002firebaseauthapi;

import pe.r;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
final class zzaeb implements zzaeg {
    private final /* synthetic */ String zza;

    public zzaeb(zzaea zzaeaVar, String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeg
    public final void zza(r rVar, Object... objArr) {
        rVar.onCodeAutoRetrievalTimeOut(this.zza);
    }
}
