package com.google.android.gms.internal.maps;

import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.Parcel;
import pb.a;

/* compiled from: com.google.android.gms:play-services-maps@@18.0.0 */
/* loaded from: classes.dex */
public final class zzg extends zza implements zzi {
    public zzg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final a zzd() {
        Parcel zzH = zzH(4, zza());
        a b9 = a.AbstractBinderC0370a.b(zzH.readStrongBinder());
        zzH.recycle();
        return b9;
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final a zze(float f10) {
        Parcel zza = zza();
        zza.writeFloat(f10);
        Parcel zzH = zzH(5, zza);
        a b9 = a.AbstractBinderC0370a.b(zzH.readStrongBinder());
        zzH.recycle();
        return b9;
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final a zzf(String str) {
        Parcel zza = zza();
        zza.writeString(str);
        Parcel zzH = zzH(2, zza);
        a b9 = a.AbstractBinderC0370a.b(zzH.readStrongBinder());
        zzH.recycle();
        return b9;
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final a zzg(Bitmap bitmap) {
        Parcel zza = zza();
        zzc.zzd(zza, bitmap);
        Parcel zzH = zzH(6, zza);
        a b9 = a.AbstractBinderC0370a.b(zzH.readStrongBinder());
        zzH.recycle();
        return b9;
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final a zzh(String str) {
        Parcel zza = zza();
        zza.writeString(str);
        Parcel zzH = zzH(3, zza);
        a b9 = a.AbstractBinderC0370a.b(zzH.readStrongBinder());
        zzH.recycle();
        return b9;
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final a zzi(String str) {
        Parcel zza = zza();
        zza.writeString(str);
        Parcel zzH = zzH(7, zza);
        a b9 = a.AbstractBinderC0370a.b(zzH.readStrongBinder());
        zzH.recycle();
        return b9;
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final a zzj(int i10) {
        Parcel zza = zza();
        zza.writeInt(i10);
        Parcel zzH = zzH(1, zza);
        a b9 = a.AbstractBinderC0370a.b(zzH.readStrongBinder());
        zzH.recycle();
        return b9;
    }
}
