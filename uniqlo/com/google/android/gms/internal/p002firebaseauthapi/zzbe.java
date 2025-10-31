package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzbe {
    public static long zza(long j10, long j11) {
        boolean z10;
        long j12 = j10 + j11;
        boolean z11 = true;
        if ((j10 ^ j11) < 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if ((j10 ^ j12) < 0) {
            z11 = false;
        }
        zzbd.zza(z10 | z11, "checkedAdd", j10, j11);
        return j12;
    }

    public static long zzb(long j10, long j11) {
        boolean z10;
        long j12 = j10 - 1;
        boolean z11 = true;
        if ((1 ^ j10) >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if ((j10 ^ j12) < 0) {
            z11 = false;
        }
        zzbd.zza(z10 | z11, "checkedSubtract", j10, 1L);
        return j12;
    }
}
