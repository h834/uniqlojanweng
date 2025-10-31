package com.google.android.recaptcha.internal;

import bt.f;
import bt.q;
import dt.c;
import java.util.concurrent.Executors;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import ws.h;
import ws.h0;
import ws.h1;
import ws.i2;
import ws.w0;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzbo {

    @NotNull
    private final g0 zza;

    @NotNull
    private final g0 zzb;

    @NotNull
    private final g0 zzc;

    @NotNull
    private final g0 zzd;

    public zzbo() {
        i2 i2Var = new i2(null);
        c cVar = w0.f35006a;
        this.zza = new f(i2Var.plus(q.f7001a));
        f a10 = h0.a(new h1(Executors.newSingleThreadExecutor()));
        h.c(a10, null, new zzbn(null), 3);
        this.zzb = a10;
        this.zzc = h0.a(w0.f35007b);
        f a11 = h0.a(new h1(Executors.newSingleThreadExecutor()));
        h.c(a11, null, new zzbm(null), 3);
        this.zzd = a11;
    }

    @NotNull
    public final g0 zza() {
        return this.zzc;
    }

    @NotNull
    public final g0 zzb() {
        return this.zza;
    }

    @NotNull
    public final g0 zzc() {
        return this.zzd;
    }

    @NotNull
    public final g0 zzd() {
        return this.zzb;
    }
}
