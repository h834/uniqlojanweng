package qb;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;
import pb.a;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class f extends zza {
    public f(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final pb.a H(pb.b bVar, String str, int i10) {
        Parcel zza = zza();
        zzc.zze(zza, bVar);
        zza.writeString(str);
        zza.writeInt(i10);
        Parcel zzB = zzB(4, zza);
        pb.a b9 = a.AbstractBinderC0370a.b(zzB.readStrongBinder());
        zzB.recycle();
        return b9;
    }

    public final pb.a Z(pb.b bVar, String str, boolean z10, long j10) {
        Parcel zza = zza();
        zzc.zze(zza, bVar);
        zza.writeString(str);
        zza.writeInt(z10 ? 1 : 0);
        zza.writeLong(j10);
        Parcel zzB = zzB(7, zza);
        pb.a b9 = a.AbstractBinderC0370a.b(zzB.readStrongBinder());
        zzB.recycle();
        return b9;
    }

    public final pb.a b(pb.b bVar, String str, int i10) {
        Parcel zza = zza();
        zzc.zze(zza, bVar);
        zza.writeString(str);
        zza.writeInt(i10);
        Parcel zzB = zzB(2, zza);
        pb.a b9 = a.AbstractBinderC0370a.b(zzB.readStrongBinder());
        zzB.recycle();
        return b9;
    }

    public final pb.a c(pb.b bVar, String str, int i10, pb.b bVar2) {
        Parcel zza = zza();
        zzc.zze(zza, bVar);
        zza.writeString(str);
        zza.writeInt(i10);
        zzc.zze(zza, bVar2);
        Parcel zzB = zzB(8, zza);
        pb.a b9 = a.AbstractBinderC0370a.b(zzB.readStrongBinder());
        zzB.recycle();
        return b9;
    }
}
