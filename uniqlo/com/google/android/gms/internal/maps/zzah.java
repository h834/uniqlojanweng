package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.Parcel;
import wb.d;

/* compiled from: com.google.android.gms:play-services-maps@@18.0.0 */
/* loaded from: classes.dex */
public final class zzah extends zza implements zzaj {
    public zzah(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.ITileProviderDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzaj
    public final d zzb(int i10, int i11, int i12) {
        Parcel zza = zza();
        zza.writeInt(i10);
        zza.writeInt(i11);
        zza.writeInt(i12);
        Parcel zzH = zzH(1, zza);
        d dVar = (d) zzc.zza(zzH, d.CREATOR);
        zzH.recycle();
        return dVar;
    }
}
