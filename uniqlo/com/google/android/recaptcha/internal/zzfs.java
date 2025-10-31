package com.google.android.recaptcha.internal;

import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzfs implements zzfe {

    @NotNull
    public static final zzfs zza = new zzfs();

    private zzfs() {
    }

    @Override // com.google.android.recaptcha.internal.zzfe
    public final void zza(int i10, @NotNull zzek zzekVar, @NotNull zzrr... zzrrVarArr) {
        if (zzrrVarArr.length == 1) {
            zzekVar.zzc().zze(i10, zzekVar.zzc().zza(zzrrVarArr[0]));
            return;
        }
        throw new zzby(4, 3, null);
    }
}
