package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.Looper;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import vb.i;
import vb.j;
import vb.k;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class zzz {
    public final e<Status> flushLocations(d dVar) {
        return dVar.b(new zzp(this, dVar));
    }

    public final Location getLastLocation(d dVar) {
        boolean z10;
        a<a.d.c> aVar = k.f33295a;
        if (dVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        r.a("GoogleApiClient parameter is required.", z10);
        dVar.getClass();
        throw new UnsupportedOperationException();
    }

    public final LocationAvailability getLocationAvailability(d dVar) {
        boolean z10;
        a<a.d.c> aVar = k.f33295a;
        if (dVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        r.a("GoogleApiClient parameter is required.", z10);
        dVar.getClass();
        throw new UnsupportedOperationException();
    }

    public final e<Status> removeLocationUpdates(d dVar, PendingIntent pendingIntent) {
        return dVar.b(new zzl(this, dVar, pendingIntent));
    }

    public final e<Status> requestLocationUpdates(d dVar, LocationRequest locationRequest, PendingIntent pendingIntent) {
        return dVar.b(new zzu(this, dVar, locationRequest, pendingIntent));
    }

    public final e<Status> setMockLocation(d dVar, Location location) {
        return dVar.b(new zzo(this, dVar, location));
    }

    public final e<Status> setMockMode(d dVar, boolean z10) {
        return dVar.b(new zzn(this, dVar, z10));
    }

    public final e<Status> removeLocationUpdates(d dVar, i iVar) {
        return dVar.b(new zzm(this, dVar, iVar));
    }

    public final e<Status> requestLocationUpdates(d dVar, LocationRequest locationRequest, i iVar, Looper looper) {
        return dVar.b(new zzt(this, dVar, locationRequest, iVar, looper));
    }

    public final e<Status> removeLocationUpdates(d dVar, j jVar) {
        return dVar.b(new zzv(this, dVar, jVar));
    }

    public final e<Status> requestLocationUpdates(d dVar, LocationRequest locationRequest, j jVar) {
        r.k(Looper.myLooper(), "Calling thread must be a prepared Looper thread.");
        return dVar.b(new zzr(this, dVar, locationRequest, jVar));
    }

    public final e<Status> requestLocationUpdates(d dVar, LocationRequest locationRequest, j jVar, Looper looper) {
        return dVar.b(new zzs(this, dVar, locationRequest, jVar, looper));
    }
}
