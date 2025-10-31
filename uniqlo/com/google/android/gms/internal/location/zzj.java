package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import gb.a;
import gb.b;
import vb.b0;
import vb.c0;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class zzj extends a {
    public static final Parcelable.Creator<zzj> CREATOR = new zzk();
    final int zza;
    final zzh zzb;
    final c0 zzc;
    final zzai zzd;

    public zzj(int i10, zzh zzhVar, IBinder iBinder, IBinder iBinder2) {
        c0 zzb;
        this.zza = i10;
        this.zzb = zzhVar;
        zzai zzaiVar = null;
        if (iBinder == null) {
            zzb = null;
        } else {
            zzb = b0.zzb(iBinder);
        }
        this.zzc = zzb;
        if (iBinder2 != null) {
            IInterface queryLocalInterface = iBinder2.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            if (queryLocalInterface instanceof zzai) {
                zzaiVar = (zzai) queryLocalInterface;
            } else {
                zzaiVar = new zzag(iBinder2);
            }
        }
        this.zzd = zzaiVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        IBinder asBinder;
        int r10 = b.r(20293, parcel);
        b.g(parcel, 1, this.zza);
        b.l(parcel, 2, this.zzb, i10, false);
        c0 c0Var = this.zzc;
        IBinder iBinder = null;
        if (c0Var == null) {
            asBinder = null;
        } else {
            asBinder = c0Var.asBinder();
        }
        b.f(parcel, 3, asBinder);
        zzai zzaiVar = this.zzd;
        if (zzaiVar != null) {
            iBinder = zzaiVar.asBinder();
        }
        b.f(parcel, 4, iBinder);
        b.s(r10, parcel);
    }
}
