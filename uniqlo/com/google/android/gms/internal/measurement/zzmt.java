package com.google.android.gms.internal.measurement;

import a0.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@22.1.2 */
/* loaded from: classes.dex */
public final class zzmt extends IllegalArgumentException {
    public zzmt(int i10, int i11) {
        super(a.j("Unpaired surrogate at index ", i10, " of ", i11));
    }
}
