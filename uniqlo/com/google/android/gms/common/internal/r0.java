package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class r0 extends zza implements t0 {
    public r0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // com.google.android.gms.common.internal.t0
    public final fb.z I(fb.x xVar) {
        Parcel zza = zza();
        zzc.zzc(zza, xVar);
        Parcel zzB = zzB(6, zza);
        fb.z zVar = (fb.z) zzc.zza(zzB, fb.z.CREATOR);
        zzB.recycle();
        return zVar;
    }

    @Override // com.google.android.gms.common.internal.t0
    public final boolean M(fb.b0 b0Var, pb.b bVar) {
        Parcel zza = zza();
        zzc.zzc(zza, b0Var);
        zzc.zze(zza, bVar);
        Parcel zzB = zzB(5, zza);
        boolean zzf = zzc.zzf(zzB);
        zzB.recycle();
        return zzf;
    }

    @Override // com.google.android.gms.common.internal.t0
    public final boolean zzi() {
        Parcel zzB = zzB(7, zza());
        boolean zzf = zzc.zzf(zzB);
        zzB.recycle();
        return zzf;
    }
}
