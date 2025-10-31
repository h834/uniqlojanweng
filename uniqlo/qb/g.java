package qb;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;
import pb.a;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class g extends zza {
    public g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final pb.a b(pb.b bVar, String str, int i10, pb.b bVar2) {
        Parcel zza = zza();
        zzc.zze(zza, bVar);
        zza.writeString(str);
        zza.writeInt(i10);
        zzc.zze(zza, bVar2);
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
        Parcel zzB = zzB(3, zza);
        pb.a b9 = a.AbstractBinderC0370a.b(zzB.readStrongBinder());
        zzB.recycle();
        return b9;
    }
}
