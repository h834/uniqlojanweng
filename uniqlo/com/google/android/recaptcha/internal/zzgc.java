package com.google.android.recaptcha.internal;

import java.math.BigInteger;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzgc {

    @NotNull
    private static final zzgb zza = new zzgb(11, ((long) Math.pow(2.0d, 32.0d)) ^ 20919936621L, (long) Math.pow(2.0d, 48.0d));

    @NotNull
    private final zzgb zzb;
    private long zzc;

    public zzgc(long j10, long j11, @NotNull zzgb zzgbVar) {
        this.zzb = zzgbVar;
        this.zzc = Math.abs(j10);
    }

    public final long zza() {
        zzgb zzgbVar = this.zzb;
        long longValue = (BigInteger.valueOf(zzgbVar.zzb()).multiply(BigInteger.valueOf(this.zzc)).mod(BigInteger.valueOf(zzgbVar.zza())).longValue() + 11) % this.zzb.zza();
        this.zzc = longValue;
        return longValue % 255;
    }
}
