package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class z0 implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final int f8809a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f8810b;

    public z0(c cVar, int i10) {
        this.f8810b = cVar;
        this.f8809a = i10;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Object obj;
        m q0Var;
        c cVar = this.f8810b;
        if (iBinder != null) {
            obj = cVar.zzq;
            synchronized (obj) {
                c cVar2 = this.f8810b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                if (queryLocalInterface != null && (queryLocalInterface instanceof m)) {
                    q0Var = (m) queryLocalInterface;
                } else {
                    q0Var = new q0(iBinder);
                }
                cVar2.zzr = q0Var;
            }
            this.f8810b.zzl(0, null, this.f8809a);
            return;
        }
        c.zzk(cVar, 16);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Object obj;
        obj = this.f8810b.zzq;
        synchronized (obj) {
            this.f8810b.zzr = null;
        }
        c cVar = this.f8810b;
        int i10 = this.f8809a;
        Handler handler = cVar.zzb;
        handler.sendMessage(handler.obtainMessage(6, i10, 1));
    }
}
