package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.api.a;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
final class zztf extends zztj {
    private final byte[] zze;
    private int zzf;
    private int zzg;
    private int zzh;

    public /* synthetic */ zztf(byte[] bArr, int i10, int i11, boolean z10, zzte zzteVar) {
        super(null);
        this.zzh = a.e.API_PRIORITY_OTHER;
        this.zze = bArr;
        this.zzf = 0;
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final int zza() {
        throw null;
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final int zzb(int i10) {
        int i11 = this.zzh;
        this.zzh = 0;
        int i12 = this.zzf + this.zzg;
        this.zzf = i12;
        if (i12 > 0) {
            this.zzg = i12;
            this.zzf = 0;
        } else {
            this.zzg = 0;
        }
        return i11;
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final int zzc() {
        throw null;
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final zztd zzd() {
        throw null;
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final String zze() {
        throw null;
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final String zzf() {
        throw null;
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final void zzg(int i10) {
        throw null;
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final void zzh(int i10) {
        throw null;
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final boolean zzi() {
        throw null;
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final boolean zzj() {
        throw null;
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final boolean zzk(int i10) {
        throw null;
    }
}
