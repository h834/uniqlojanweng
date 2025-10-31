package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import gb.a;
import gb.b;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.1.2 */
/* loaded from: classes.dex */
public final class zzdw extends a {
    public static final Parcelable.Creator<zzdw> CREATOR = new zzdv();
    public final long zza;
    public final long zzb;
    public final boolean zzc;
    public final String zzd;
    public final String zze;
    public final String zzf;
    public final Bundle zzg;
    public final String zzh;

    public zzdw(long j10, long j11, boolean z10, String str, String str2, String str3, Bundle bundle, String str4) {
        this.zza = j10;
        this.zzb = j11;
        this.zzc = z10;
        this.zzd = str;
        this.zze = str2;
        this.zzf = str3;
        this.zzg = bundle;
        this.zzh = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = b.r(20293, parcel);
        b.j(parcel, 1, this.zza);
        b.j(parcel, 2, this.zzb);
        b.a(parcel, 3, this.zzc);
        b.m(parcel, 4, this.zzd, false);
        b.m(parcel, 5, this.zze, false);
        b.m(parcel, 6, this.zzf, false);
        b.c(parcel, 7, this.zzg, false);
        b.m(parcel, 8, this.zzh, false);
        b.s(r10, parcel);
    }
}
