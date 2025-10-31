package com.google.android.gms.internal.measurement;

import ag.x;
import android.content.Context;
import wd.i;
import wd.r;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class zzgv extends zzhu {
    private final Context zza;
    private final r<i<zzhh>> zzb;

    public zzgv(Context context, r<i<zzhh>> rVar) {
        if (context != null) {
            this.zza = context;
            this.zzb = rVar;
            return;
        }
        throw new NullPointerException("Null context");
    }

    public final boolean equals(Object obj) {
        r<i<zzhh>> rVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzhu) {
            zzhu zzhuVar = (zzhu) obj;
            if (this.zza.equals(zzhuVar.zza()) && ((rVar = this.zzb) != null ? rVar.equals(zzhuVar.zzb()) : zzhuVar.zzb() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.zza.hashCode() ^ 1000003) * 1000003;
        r<i<zzhh>> rVar = this.zzb;
        if (rVar == null) {
            hashCode = 0;
        } else {
            hashCode = rVar.hashCode();
        }
        return hashCode2 ^ hashCode;
    }

    public final String toString() {
        return x.i("FlagsContext{context=", String.valueOf(this.zza), ", hermeticFileOverrides=", String.valueOf(this.zzb), "}");
    }

    @Override // com.google.android.gms.internal.measurement.zzhu
    public final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzhu
    public final r<i<zzhh>> zzb() {
        return this.zzb;
    }
}
