package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.g;
import com.google.android.gms.common.api.internal.j;
import com.google.android.gms.common.api.internal.k;
import com.google.android.gms.common.api.internal.m;
import com.google.android.gms.common.internal.e;
import com.google.android.gms.common.internal.h;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.OnTokenCanceledListener;
import fb.d;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import vb.h1;
import vb.i;
import vb.l;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class zzbe extends h {
    public static final /* synthetic */ int zze = 0;
    private final Map zzf;
    private final Map zzg;
    private final Map zzh;
    private final String zzi;
    private boolean zzj;

    public zzbe(Context context, Looper looper, e eVar, com.google.android.gms.common.api.internal.e eVar2, m mVar, String str) {
        super(context, looper, 23, eVar, eVar2, mVar);
        this.zzf = new HashMap();
        this.zzg = new HashMap();
        this.zzh = new HashMap();
        this.zzi = str;
    }

    private final boolean zzG(d dVar) {
        d dVar2;
        d[] availableFeatures = getAvailableFeatures();
        if (availableFeatures == null) {
            return false;
        }
        int length = availableFeatures.length;
        int i10 = 0;
        while (true) {
            if (i10 < length) {
                dVar2 = availableFeatures[i10];
                if (dVar.f13679a.equals(dVar2.f13679a)) {
                    break;
                }
                i10++;
            } else {
                dVar2 = null;
                break;
            }
        }
        if (dVar2 == null || dVar2.X() < dVar.X()) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.common.internal.c
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        if (queryLocalInterface instanceof zzam) {
            return (zzam) queryLocalInterface;
        }
        return new zzal(iBinder);
    }

    @Override // com.google.android.gms.common.internal.c, com.google.android.gms.common.api.a.f
    public final void disconnect() {
        synchronized (this) {
            if (isConnected()) {
                try {
                    synchronized (this.zzf) {
                        Iterator it = this.zzf.values().iterator();
                        while (it.hasNext()) {
                            ((zzam) getService()).zzz(zzbh.zzb((zzbc) it.next(), null));
                        }
                        this.zzf.clear();
                    }
                    synchronized (this.zzg) {
                        Iterator it2 = this.zzg.values().iterator();
                        while (it2.hasNext()) {
                            ((zzam) getService()).zzz(zzbh.zza((zzay) it2.next(), null));
                        }
                        this.zzg.clear();
                    }
                    synchronized (this.zzh) {
                        Iterator it3 = this.zzh.values().iterator();
                        while (it3.hasNext()) {
                            ((zzam) getService()).zzy(new zzj(2, null, (zzaz) it3.next(), null));
                        }
                        this.zzh.clear();
                    }
                    if (this.zzj) {
                        zzF(false, new zzat(this));
                    }
                } catch (Exception e10) {
                    Log.e("LocationClientImpl", "Client disconnected before listeners could be cleaned up", e10);
                }
            }
            super.disconnect();
        }
    }

    @Override // com.google.android.gms.common.internal.c
    public final d[] getApiFeatures() {
        return h1.f33294e;
    }

    @Override // com.google.android.gms.common.internal.c
    public final Bundle getGetServiceRequestExtraArgs() {
        Bundle bundle = new Bundle();
        bundle.putString("client_name", this.zzi);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.c, com.google.android.gms.common.api.a.f
    public final int getMinApkVersion() {
        return 11717000;
    }

    @Override // com.google.android.gms.common.internal.c
    public final String getServiceDescriptor() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // com.google.android.gms.common.internal.c
    public final String getStartServiceAction() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // com.google.android.gms.common.internal.c
    public final boolean usesClientTelemetry() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzA(PendingIntent pendingIntent, zzai zzaiVar) {
        ((zzam) getService()).zzz(new zzbh(2, null, null, null, pendingIntent, zzaiVar, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzB(zzbf zzbfVar, j jVar, zzai zzaiVar) {
        zzay zzayVar;
        j.a aVar = jVar.f8575c;
        if (aVar == null) {
            Log.e("LocationClientImpl", "requested location updates on dead listener", new RuntimeException());
            return;
        }
        getContext();
        synchronized (this) {
            synchronized (this.zzg) {
                zzay zzayVar2 = (zzay) this.zzg.get(aVar);
                if (zzayVar2 == null) {
                    zzayVar2 = new zzay(jVar);
                    this.zzg.put(aVar, zzayVar2);
                }
                zzayVar = zzayVar2;
            }
            ((zzam) getService()).zzz(new zzbh(1, zzbfVar, null, zzayVar, null, zzaiVar, aVar.a()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzC(zzbf zzbfVar, j jVar, zzai zzaiVar) {
        zzbc zzbcVar;
        j.a aVar = jVar.f8575c;
        if (aVar == null) {
            Log.e("LocationClientImpl", "requested location updates on dead listener", new RuntimeException());
            return;
        }
        getContext();
        synchronized (this) {
            synchronized (this.zzf) {
                zzbc zzbcVar2 = (zzbc) this.zzf.get(aVar);
                if (zzbcVar2 == null) {
                    zzbcVar2 = new zzbc(jVar);
                    this.zzf.put(aVar, zzbcVar2);
                }
                zzbcVar = zzbcVar2;
            }
            ((zzam) getService()).zzz(new zzbh(1, zzbfVar, zzbcVar, null, null, zzaiVar, aVar.a()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzD(zzbf zzbfVar, PendingIntent pendingIntent, zzai zzaiVar) {
        getContext();
        zzam zzamVar = (zzam) getService();
        int hashCode = pendingIntent.hashCode();
        StringBuilder sb2 = new StringBuilder(25);
        sb2.append("PendingIntent@");
        sb2.append(hashCode);
        zzamVar.zzz(new zzbh(1, zzbfVar, null, null, pendingIntent, zzaiVar, sb2.toString()));
    }

    public final void zzE(Location location, g gVar) {
        if (zzG(h1.f33293d)) {
            ((zzam) getService()).zzv(location, gVar);
        } else {
            ((zzam) getService()).zzu(location);
            gVar.onResult(Status.f8485e);
        }
    }

    public final void zzF(boolean z10, g gVar) {
        if (zzG(h1.f33292c)) {
            ((zzam) getService()).zzx(z10, gVar);
        } else {
            ((zzam) getService()).zzw(z10);
            gVar.onResult(Status.f8485e);
        }
        this.zzj = z10;
    }

    public final LocationAvailability zzp() {
        return ((zzam) getService()).zzf(getContext().getPackageName());
    }

    public final void zzq(vb.g gVar, PendingIntent pendingIntent, com.google.android.gms.common.api.internal.d dVar) {
        if (gVar != null) {
            if (pendingIntent != null) {
                if (dVar != null) {
                    ((zzam) getService()).zzg(gVar, pendingIntent, new zzba(dVar));
                    return;
                }
                throw new NullPointerException("ResultHolder not provided.");
            }
            throw new NullPointerException("PendingIntent must be specified.");
        }
        throw new NullPointerException("geofencingRequest can't be null.");
    }

    public final void zzr(l lVar, com.google.android.gms.common.api.internal.d dVar, String str) {
        boolean z10;
        boolean z11 = true;
        if (lVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        r.a("locationSettingsRequest can't be null nor empty.", z10);
        if (dVar == null) {
            z11 = false;
        }
        r.a("listener can't be null.", z11);
        ((zzam) getService()).zzh(lVar, new zzbd(dVar), null);
    }

    public final void zzs(zzai zzaiVar) {
        ((zzam) getService()).zzi(zzaiVar);
    }

    public final void zzt(vb.d dVar, CancellationToken cancellationToken, zzao zzaoVar) {
        if (zzG(h1.f33290a)) {
            final com.google.android.gms.common.internal.l zze2 = ((zzam) getService()).zze(dVar, zzaoVar);
            if (cancellationToken != null) {
                cancellationToken.onCanceledRequested(new OnTokenCanceledListener() { // from class: com.google.android.gms.internal.location.zzar
                    @Override // com.google.android.gms.tasks.OnTokenCanceledListener
                    public final void onCanceled() {
                        try {
                            com.google.android.gms.common.internal.l.this.cancel();
                        } catch (RemoteException unused) {
                        }
                    }
                });
                return;
            }
            return;
        }
        final AtomicReference atomicReference = new AtomicReference();
        OnTokenCanceledListener onTokenCanceledListener = new OnTokenCanceledListener() { // from class: com.google.android.gms.internal.location.zzas
            @Override // com.google.android.gms.tasks.OnTokenCanceledListener
            public final void onCanceled() {
                zzbe zzbeVar = zzbe.this;
                j jVar = (j) atomicReference.get();
                r.j(jVar);
                j.a aVar = jVar.f8575c;
                if (aVar != null) {
                    try {
                        zzbeVar.zzy(aVar, null);
                    } catch (RemoteException unused) {
                    }
                }
            }
        };
        j a10 = k.a(zzbn.zza(Looper.getMainLooper()), new zzau(this, zzaoVar, onTokenCanceledListener), i.class.getSimpleName());
        atomicReference.set(a10);
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(onTokenCanceledListener);
        }
        LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, false, Long.MAX_VALUE, a.e.API_PRIORITY_OTHER, 0.0f, 0L, true);
        locationRequest.Y(dVar.f33274c);
        locationRequest.X(0L);
        locationRequest.f8886d = true;
        locationRequest.f8885c = 0L;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j10 = Long.MAX_VALUE;
        long j11 = Long.MAX_VALUE - elapsedRealtime;
        long j12 = dVar.f33275d;
        if (j12 <= j11) {
            j10 = j12 + elapsedRealtime;
        }
        locationRequest.f8887e = j10;
        if (j10 < 0) {
            locationRequest.f8887e = 0L;
        }
        zzbf zzc = zzbf.zzc(null, locationRequest);
        zzc.zzj = true;
        zzc.zze(dVar.f33272a);
        zzB(zzc, a10, new zzav(this, zzaoVar));
    }

    public final void zzu(vb.h hVar, zzao zzaoVar) {
        if (zzG(h1.f33291b)) {
            ((zzam) getService()).zzj(hVar, zzaoVar);
        } else {
            zzaoVar.zzb(Status.f8485e, ((zzam) getService()).zzd());
        }
    }

    public final void zzv(PendingIntent pendingIntent) {
        r.j(pendingIntent);
        ((zzam) getService()).zzl(pendingIntent);
    }

    public final void zzw(PendingIntent pendingIntent, com.google.android.gms.common.api.internal.d dVar) {
        if (pendingIntent != null) {
            if (dVar != null) {
                ((zzam) getService()).zzn(pendingIntent, new zzba(dVar), getContext().getPackageName());
                return;
            }
            throw new NullPointerException("ResultHolder not provided.");
        }
        throw new NullPointerException("PendingIntent must be specified.");
    }

    public final void zzx(List list, com.google.android.gms.common.api.internal.d dVar) {
        boolean z10;
        if (list != null && list.size() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        r.a("geofenceRequestIds can't be null nor empty.", z10);
        if (dVar != null) {
            ((zzam) getService()).zzo((String[]) list.toArray(new String[0]), new zzba(dVar), getContext().getPackageName());
            return;
        }
        throw new NullPointerException("ResultHolder not provided.");
    }

    public final void zzy(j.a aVar, zzai zzaiVar) {
        if (aVar != null) {
            synchronized (this.zzg) {
                zzay zzayVar = (zzay) this.zzg.remove(aVar);
                if (zzayVar != null) {
                    zzayVar.zzc();
                    ((zzam) getService()).zzz(zzbh.zza(zzayVar, zzaiVar));
                }
            }
            return;
        }
        throw new NullPointerException("Invalid null listener key");
    }

    public final void zzz(j.a aVar, zzai zzaiVar) {
        if (aVar != null) {
            synchronized (this.zzf) {
                zzbc zzbcVar = (zzbc) this.zzf.remove(aVar);
                if (zzbcVar != null) {
                    zzbcVar.zzc();
                    ((zzam) getService()).zzz(zzbh.zzb(zzbcVar, zzaiVar));
                }
            }
            return;
        }
        throw new NullPointerException("Invalid null listener key");
    }
}
