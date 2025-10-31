package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzpp extends RuntimeException {
    public zzpp(String str) {
        super(str);
    }

    public static <T> T zza(zzpo<T> zzpoVar) {
        try {
            return zzpoVar.zza();
        } catch (Exception e10) {
            throw new zzpp(e10);
        }
    }

    private zzpp(Throwable th2) {
        super(th2);
    }

    public zzpp(String str, Throwable th2) {
        super(str, th2);
    }
}
