package com.google.android.recaptcha.internal;

import a2.p;
import bs.a;
import kotlin.text.r;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzbp implements Comparable {
    private int zza;
    private long zzb;
    private long zzc;

    @NotNull
    public final String toString() {
        String C = r.C(String.valueOf(this.zzb / this.zza), 10);
        String C2 = r.C(String.valueOf(this.zzc), 10);
        String C3 = r.C(String.valueOf(this.zzb), 10);
        String C4 = r.C(String.valueOf(this.zza), 5);
        StringBuilder n10 = p.n("avgExecutionTime: ", C, " us| maxExecutionTime: ", C2, " us| totalTime: ");
        n10.append(C3);
        n10.append(" us| #Usages: ");
        n10.append(C4);
        return n10.toString();
    }

    @Override // java.lang.Comparable
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(@NotNull zzbp zzbpVar) {
        return a.a(Long.valueOf(this.zzb), Long.valueOf(zzbpVar.zzb));
    }

    public final int zzb() {
        return this.zza;
    }

    public final long zzc() {
        return this.zzc;
    }

    public final long zzd() {
        return this.zzb;
    }

    public final void zze(long j10) {
        this.zzc = j10;
    }

    public final void zzf(long j10) {
        this.zzb = j10;
    }

    public final void zzg(int i10) {
        this.zza = i10;
    }
}
