package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.IInterface;
import com.google.android.gms.common.internal.l;
import com.google.android.gms.location.LocationAvailability;
import vb.c;
import vb.d;
import vb.g;
import vb.h;
import vb.q;
import vb.u0;
import vb.z0;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public interface zzam extends IInterface {
    @Deprecated
    Location zzd();

    l zze(d dVar, zzao zzaoVar);

    LocationAvailability zzf(String str);

    void zzg(g gVar, PendingIntent pendingIntent, zzak zzakVar);

    void zzh(vb.l lVar, zzaq zzaqVar, String str);

    void zzi(zzai zzaiVar);

    void zzj(h hVar, zzao zzaoVar);

    void zzk(PendingIntent pendingIntent, com.google.android.gms.common.api.internal.g gVar);

    void zzl(PendingIntent pendingIntent);

    void zzm(u0 u0Var, zzak zzakVar);

    void zzn(PendingIntent pendingIntent, zzak zzakVar, String str);

    void zzo(String[] strArr, zzak zzakVar, String str);

    void zzp(PendingIntent pendingIntent, com.google.android.gms.common.api.internal.g gVar);

    void zzq(c cVar, PendingIntent pendingIntent, com.google.android.gms.common.api.internal.g gVar);

    void zzr(long j10, boolean z10, PendingIntent pendingIntent);

    void zzs(z0 z0Var, PendingIntent pendingIntent, com.google.android.gms.common.api.internal.g gVar);

    void zzt(PendingIntent pendingIntent, q qVar, com.google.android.gms.common.api.internal.g gVar);

    @Deprecated
    void zzu(Location location);

    void zzv(Location location, com.google.android.gms.common.api.internal.g gVar);

    @Deprecated
    void zzw(boolean z10);

    void zzx(boolean z10, com.google.android.gms.common.api.internal.g gVar);

    void zzy(zzj zzjVar);

    void zzz(zzbh zzbhVar);
}
