package com.google.android.recaptcha.internal;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import zr.z;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzeg {

    @NotNull
    private final zzhb zza;

    public zzeg() {
        this(1);
    }

    @NotNull
    public final List zwk() {
        return zza();
    }

    @NotNull
    public final List zza() {
        return z.M(this.zza);
    }

    public final boolean zzb(@NotNull List list) {
        this.zza.add(list);
        return true;
    }

    public zzeg(int i10) {
        this.zza = zzhb.zza(i10);
    }
}
