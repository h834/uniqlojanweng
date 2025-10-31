package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.internal.r;
import java.util.ArrayList;
import java.util.List;
import vb.f;
import vb.g;
import vb.u0;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class zzaf {
    @Deprecated
    public final e<Status> addGeofences(d dVar, List<f> list, PendingIntent pendingIntent) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (f fVar : list) {
                if (fVar != null) {
                    r.a("Geofence must be created using Geofence.Builder.", fVar instanceof zzbj);
                    arrayList.add((zzbj) fVar);
                }
            }
        }
        r.a("No geofence has been added to this request.", !arrayList.isEmpty());
        return dVar.b(new zzac(this, dVar, new g(5, "", null, arrayList), pendingIntent));
    }

    public final e<Status> removeGeofences(d dVar, PendingIntent pendingIntent) {
        if (pendingIntent != null) {
            return zza(dVar, new u0(null, pendingIntent, ""));
        }
        throw new NullPointerException("PendingIntent can not be null.");
    }

    public final e zza(d dVar, u0 u0Var) {
        return dVar.b(new zzad(this, dVar, u0Var));
    }

    public final e<Status> removeGeofences(d dVar, List<String> list) {
        if (list != null) {
            r.a("Geofences must contains at least one id.", !list.isEmpty());
            return zza(dVar, new u0(list, null, ""));
        }
        throw new NullPointerException("geofence can't be null.");
    }

    public final e<Status> addGeofences(d dVar, g gVar, PendingIntent pendingIntent) {
        return dVar.b(new zzac(this, dVar, gVar, pendingIntent));
    }
}
