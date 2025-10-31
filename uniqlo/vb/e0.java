package vb;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.location.zzb;
import com.google.android.gms.internal.location.zzc;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public abstract class e0 extends zzb implements f0 {
    public e0() {
        super("com.google.android.gms.location.ILocationCallback");
    }

    public static f0 zzb(IBinder iBinder) {
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        if (queryLocalInterface instanceof f0) {
            return (f0) queryLocalInterface;
        }
        return new d0(iBinder);
    }

    @Override // com.google.android.gms.internal.location.zzb
    public final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            if (i10 != 2) {
                return false;
            }
            zzd((LocationAvailability) zzc.zza(parcel, LocationAvailability.CREATOR));
        } else {
            zze((LocationResult) zzc.zza(parcel, LocationResult.CREATOR));
        }
        return true;
    }
}
