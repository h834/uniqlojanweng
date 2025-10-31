package com.google.android.gms.internal.location;

import ag.x;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.util.VisibleForTesting;
import gb.a;
import gb.b;
import java.util.Collections;
import java.util.List;
import vb.f1;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class zzh extends a {
    final f1 zzc;
    final List zzd;
    final String zze;

    @VisibleForTesting
    static final List zza = Collections.emptyList();
    static final f1 zzb = new f1();
    public static final Parcelable.Creator<zzh> CREATOR = new zzi();

    public zzh(f1 f1Var, List list, String str) {
        this.zzc = f1Var;
        this.zzd = list;
        this.zze = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzh)) {
            return false;
        }
        zzh zzhVar = (zzh) obj;
        if (!p.a(this.zzc, zzhVar.zzc) || !p.a(this.zzd, zzhVar.zzd) || !p.a(this.zze, zzhVar.zze)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.zzc.hashCode();
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzc);
        String valueOf2 = String.valueOf(this.zzd);
        String str = this.zze;
        int length = valueOf.length();
        StringBuilder sb2 = new StringBuilder(length + 77 + valueOf2.length() + String.valueOf(str).length());
        x.m(sb2, "DeviceOrientationRequestInternal{deviceOrientationRequest=", valueOf, ", clients=", valueOf2);
        sb2.append(", tag='");
        sb2.append(str);
        sb2.append("'}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = b.r(20293, parcel);
        b.l(parcel, 1, this.zzc, i10, false);
        b.q(parcel, 2, this.zzd, false);
        b.m(parcel, 3, this.zze, false);
        b.s(r10, parcel);
    }
}
