package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import zr.b0;
import zr.m;
import zr.z;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzgf {

    @NotNull
    private List zza = b0.f39229a;

    public final long zza(@NotNull long[] jArr) {
        Iterator it = z.D(m.l(jArr), this.zza).iterator();
        if (it.hasNext()) {
            Object next = it.next();
            while (it.hasNext()) {
                next = Long.valueOf(((Number) next).longValue() ^ ((Number) it.next()).longValue());
            }
            return ((Number) next).longValue();
        }
        throw new UnsupportedOperationException("Empty collection can't be reduced.");
    }

    public final void zzb(@NotNull long[] jArr) {
        this.zza = m.l(jArr);
    }
}
