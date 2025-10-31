package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.e;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class zzg {
    public final e<Status> removeActivityUpdates(d dVar, PendingIntent pendingIntent) {
        return dVar.b(new zze(this, dVar, pendingIntent));
    }

    public final e<Status> requestActivityUpdates(d dVar, long j10, PendingIntent pendingIntent) {
        return dVar.b(new zzd(this, dVar, j10, pendingIntent));
    }
}
