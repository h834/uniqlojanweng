package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import gb.a;
import gb.b;
import vb.e0;
import vb.f0;
import vb.h0;
import vb.i0;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class zzbh extends a {
    public static final Parcelable.Creator<zzbh> CREATOR = new zzbi();
    private final int zza;
    private final zzbf zzb;
    private final i0 zzc;
    private final f0 zzd;
    private final PendingIntent zze;
    private final zzai zzf;
    private final String zzg;

    public zzbh(int i10, zzbf zzbfVar, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        i0 i0Var;
        f0 f0Var;
        this.zza = i10;
        this.zzb = zzbfVar;
        zzai zzaiVar = null;
        if (iBinder != null) {
            i0Var = h0.zzb(iBinder);
        } else {
            i0Var = null;
        }
        this.zzc = i0Var;
        this.zze = pendingIntent;
        if (iBinder2 != null) {
            f0Var = e0.zzb(iBinder2);
        } else {
            f0Var = null;
        }
        this.zzd = f0Var;
        if (iBinder3 != null) {
            IInterface queryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            if (queryLocalInterface instanceof zzai) {
                zzaiVar = (zzai) queryLocalInterface;
            } else {
                zzaiVar = new zzag(iBinder3);
            }
        }
        this.zzf = zzaiVar;
        this.zzg = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r9v0, types: [vb.f0, android.os.IBinder] */
    public static zzbh zza(f0 f0Var, zzai zzaiVar) {
        if (zzaiVar == null) {
            zzaiVar = null;
        }
        return new zzbh(2, null, null, f0Var, null, zzaiVar, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r9v0, types: [vb.i0, android.os.IBinder] */
    public static zzbh zzb(i0 i0Var, zzai zzaiVar) {
        if (zzaiVar == null) {
            zzaiVar = null;
        }
        return new zzbh(2, null, i0Var, null, null, zzaiVar, null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        IBinder asBinder;
        IBinder asBinder2;
        int r10 = b.r(20293, parcel);
        b.g(parcel, 1, this.zza);
        b.l(parcel, 2, this.zzb, i10, false);
        i0 i0Var = this.zzc;
        IBinder iBinder = null;
        if (i0Var == null) {
            asBinder = null;
        } else {
            asBinder = i0Var.asBinder();
        }
        b.f(parcel, 3, asBinder);
        b.l(parcel, 4, this.zze, i10, false);
        f0 f0Var = this.zzd;
        if (f0Var == null) {
            asBinder2 = null;
        } else {
            asBinder2 = f0Var.asBinder();
        }
        b.f(parcel, 5, asBinder2);
        zzai zzaiVar = this.zzf;
        if (zzaiVar != null) {
            iBinder = zzaiVar.asBinder();
        }
        b.f(parcel, 6, iBinder);
        b.m(parcel, 8, this.zzg, false);
        b.s(r10, parcel);
    }
}
