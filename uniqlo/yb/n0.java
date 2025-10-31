package yb;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.zzbu;
import com.google.android.gms.internal.measurement.zzbw;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class n0 extends zzbu implements m0 {
    public n0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // yb.m0
    public final byte[] C(z zVar, String str) {
        Parcel a_ = a_();
        zzbw.zza(a_, zVar);
        a_.writeString(str);
        Parcel zza = zza(9, a_);
        byte[] createByteArray = zza.createByteArray();
        zza.recycle();
        return createByteArray;
    }

    @Override // yb.m0
    public final void E(u5 u5Var) {
        Parcel a_ = a_();
        zzbw.zza(a_, u5Var);
        zzb(20, a_);
    }

    @Override // yb.m0
    public final void K(u5 u5Var) {
        Parcel a_ = a_();
        zzbw.zza(a_, u5Var);
        zzb(26, a_);
    }

    @Override // yb.m0
    public final void P(u5 u5Var) {
        Parcel a_ = a_();
        zzbw.zza(a_, u5Var);
        zzb(6, a_);
    }

    @Override // yb.m0
    public final void Q(u5 u5Var) {
        Parcel a_ = a_();
        zzbw.zza(a_, u5Var);
        zzb(25, a_);
    }

    @Override // yb.m0
    public final void R(z zVar, u5 u5Var) {
        Parcel a_ = a_();
        zzbw.zza(a_, zVar);
        zzbw.zza(a_, u5Var);
        zzb(1, a_);
    }

    @Override // yb.m0
    public final h V(u5 u5Var) {
        Parcel a_ = a_();
        zzbw.zza(a_, u5Var);
        Parcel zza = zza(21, a_);
        h hVar = (h) zzbw.zza(zza, h.CREATOR);
        zza.recycle();
        return hVar;
    }

    @Override // yb.m0
    public final List d(Bundle bundle, u5 u5Var) {
        Parcel a_ = a_();
        zzbw.zza(a_, u5Var);
        zzbw.zza(a_, bundle);
        Parcel zza = zza(24, a_);
        ArrayList createTypedArrayList = zza.createTypedArrayList(m5.CREATOR);
        zza.recycle();
        return createTypedArrayList;
    }

    @Override // yb.m0
    public final List<z5> f(String str, String str2, boolean z10, u5 u5Var) {
        Parcel a_ = a_();
        a_.writeString(str);
        a_.writeString(str2);
        zzbw.zza(a_, z10);
        zzbw.zza(a_, u5Var);
        Parcel zza = zza(14, a_);
        ArrayList createTypedArrayList = zza.createTypedArrayList(z5.CREATOR);
        zza.recycle();
        return createTypedArrayList;
    }

    @Override // yb.m0
    public final String h(u5 u5Var) {
        Parcel a_ = a_();
        zzbw.zza(a_, u5Var);
        Parcel zza = zza(11, a_);
        String readString = zza.readString();
        zza.recycle();
        return readString;
    }

    @Override // yb.m0
    public final List<z5> l(String str, String str2, String str3, boolean z10) {
        Parcel a_ = a_();
        a_.writeString(str);
        a_.writeString(str2);
        a_.writeString(str3);
        zzbw.zza(a_, z10);
        Parcel zza = zza(15, a_);
        ArrayList createTypedArrayList = zza.createTypedArrayList(z5.CREATOR);
        zza.recycle();
        return createTypedArrayList;
    }

    @Override // yb.m0
    public final void n(u5 u5Var) {
        Parcel a_ = a_();
        zzbw.zza(a_, u5Var);
        zzb(27, a_);
    }

    @Override // yb.m0
    public final void o(d dVar, u5 u5Var) {
        Parcel a_ = a_();
        zzbw.zza(a_, dVar);
        zzbw.zza(a_, u5Var);
        zzb(12, a_);
    }

    @Override // yb.m0
    public final void p(z5 z5Var, u5 u5Var) {
        Parcel a_ = a_();
        zzbw.zza(a_, z5Var);
        zzbw.zza(a_, u5Var);
        zzb(2, a_);
    }

    @Override // yb.m0
    public final void q(u5 u5Var) {
        Parcel a_ = a_();
        zzbw.zza(a_, u5Var);
        zzb(4, a_);
    }

    @Override // yb.m0
    public final void t(long j10, String str, String str2, String str3) {
        Parcel a_ = a_();
        a_.writeLong(j10);
        a_.writeString(str);
        a_.writeString(str2);
        a_.writeString(str3);
        zzb(10, a_);
    }

    @Override // yb.m0
    public final List<d> u(String str, String str2, String str3) {
        Parcel a_ = a_();
        a_.writeString(str);
        a_.writeString(str2);
        a_.writeString(str3);
        Parcel zza = zza(17, a_);
        ArrayList createTypedArrayList = zza.createTypedArrayList(d.CREATOR);
        zza.recycle();
        return createTypedArrayList;
    }

    @Override // yb.m0
    public final List<d> x(String str, String str2, u5 u5Var) {
        Parcel a_ = a_();
        a_.writeString(str);
        a_.writeString(str2);
        zzbw.zza(a_, u5Var);
        Parcel zza = zza(16, a_);
        ArrayList createTypedArrayList = zza.createTypedArrayList(d.CREATOR);
        zza.recycle();
        return createTypedArrayList;
    }

    @Override // yb.m0
    public final void y(u5 u5Var) {
        Parcel a_ = a_();
        zzbw.zza(a_, u5Var);
        zzb(18, a_);
    }

    @Override // yb.m0
    /* renamed from: d */
    public final void mo8d(Bundle bundle, u5 u5Var) {
        Parcel a_ = a_();
        zzbw.zza(a_, bundle);
        zzbw.zza(a_, u5Var);
        zzb(19, a_);
    }
}
