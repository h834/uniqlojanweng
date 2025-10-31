package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.r;
import gb.a;
import gb.b;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class zzav extends a {
    public static final Parcelable.Creator<zzav> CREATOR = new zzaw();
    final int zza;
    public final String zzb;
    public final int zzc;

    public zzav(int i10, String str, int i11) {
        this.zza = 1;
        r.j(str);
        this.zzb = str;
        this.zzc = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = b.r(20293, parcel);
        b.g(parcel, 1, this.zza);
        b.m(parcel, 2, this.zzb, false);
        b.g(parcel, 3, this.zzc);
        b.s(r10, parcel);
    }

    public zzav(String str, int i10) {
        this(1, str, i10);
    }
}
