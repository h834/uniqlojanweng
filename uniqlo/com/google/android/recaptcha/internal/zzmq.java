package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
final class zzmq implements Iterator {
    final /* synthetic */ zzmu zza;
    private int zzb = -1;
    private boolean zzc;
    private Iterator zzd;

    public /* synthetic */ zzmq(zzmu zzmuVar, zzmp zzmpVar) {
        this.zza = zzmuVar;
    }

    private final Iterator zza() {
        if (this.zzd == null) {
            this.zzd = zzmu.zzh(this.zza).entrySet().iterator();
        }
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zzb + 1 < zzmu.zzf(this.zza).size()) {
            return true;
        }
        if (!zzmu.zzh(this.zza).isEmpty() && zza().hasNext()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.zzc = true;
        int i10 = this.zzb + 1;
        this.zzb = i10;
        if (i10 < zzmu.zzf(this.zza).size()) {
            return (Map.Entry) zzmu.zzf(this.zza).get(this.zzb);
        }
        return (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.zzc) {
            this.zzc = false;
            zzmu.zzi(this.zza);
            if (this.zzb < zzmu.zzf(this.zza).size()) {
                zzmu zzmuVar = this.zza;
                int i10 = this.zzb;
                this.zzb = i10 - 1;
                zzmu.zzd(zzmuVar, i10);
                return;
            }
            zza().remove();
            return;
        }
        throw new IllegalStateException("remove() was called before next()");
    }
}
