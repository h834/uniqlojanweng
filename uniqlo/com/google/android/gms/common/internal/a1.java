package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.c;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class a1 extends n0 {

    /* renamed from: g, reason: collision with root package name */
    public final IBinder f8675g;
    public final /* synthetic */ c h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(c cVar, int i10, IBinder iBinder, Bundle bundle) {
        super(cVar, i10, bundle);
        this.h = cVar;
        this.f8675g = iBinder;
    }

    @Override // com.google.android.gms.common.internal.n0
    public final void c(fb.b bVar) {
        c cVar = this.h;
        if (cVar.zzx != null) {
            cVar.zzx.c(bVar);
        }
        cVar.onConnectionFailed(bVar);
    }

    @Override // com.google.android.gms.common.internal.n0
    public final boolean d() {
        c.a aVar;
        c.a aVar2;
        IBinder iBinder = this.f8675g;
        try {
            r.j(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            c cVar = this.h;
            if (!cVar.getServiceDescriptor().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + cVar.getServiceDescriptor() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface createServiceInterface = cVar.createServiceInterface(iBinder);
            if (createServiceInterface != null && (c.zzn(cVar, 2, 4, createServiceInterface) || c.zzn(cVar, 3, 4, createServiceInterface))) {
                cVar.zzB = null;
                Bundle connectionHint = cVar.getConnectionHint();
                aVar = cVar.zzw;
                if (aVar != null) {
                    aVar2 = cVar.zzw;
                    aVar2.a(connectionHint);
                    return true;
                }
                return true;
            }
            return false;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
