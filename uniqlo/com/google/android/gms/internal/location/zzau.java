package com.google.android.gms.internal.location;

import android.location.Location;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnTokenCanceledListener;
import java.util.List;
import vb.i;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
final class zzau extends i {
    final /* synthetic */ zzao zza;
    final /* synthetic */ OnTokenCanceledListener zzb;

    public zzau(zzbe zzbeVar, zzao zzaoVar, OnTokenCanceledListener onTokenCanceledListener) {
        this.zza = zzaoVar;
        this.zzb = onTokenCanceledListener;
    }

    @Override // vb.i
    public final void onLocationResult(LocationResult locationResult) {
        Location location;
        try {
            zzao zzaoVar = this.zza;
            Status status = Status.f8485e;
            List list = locationResult.f8893a;
            int size = list.size();
            if (size == 0) {
                location = null;
            } else {
                location = (Location) list.get(size - 1);
            }
            zzaoVar.zzb(status, location);
            this.zzb.onCanceled();
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // vb.i
    public final void onLocationAvailability(LocationAvailability locationAvailability) {
    }
}
