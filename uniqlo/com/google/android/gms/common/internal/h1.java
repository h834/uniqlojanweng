package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class h1 implements ServiceConnection, k1 {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f8729a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public int f8730b = 2;

    /* renamed from: c, reason: collision with root package name */
    public boolean f8731c;

    /* renamed from: d, reason: collision with root package name */
    public IBinder f8732d;

    /* renamed from: e, reason: collision with root package name */
    public final g1 f8733e;

    /* renamed from: f, reason: collision with root package name */
    public ComponentName f8734f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j1 f8735g;

    public h1(j1 j1Var, g1 g1Var) {
        this.f8735g = j1Var;
        this.f8733e = g1Var;
    }

    public final void a(String str, Executor executor) {
        boolean z10;
        StrictMode.VmPolicy.Builder permitUnsafeIntentLaunch;
        this.f8730b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (Build.VERSION.SDK_INT >= 31) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            permitUnsafeIntentLaunch = new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch();
            StrictMode.setVmPolicy(permitUnsafeIntentLaunch.build());
        }
        try {
            j1 j1Var = this.f8735g;
            lb.a aVar = j1Var.f8752g;
            Context context = j1Var.f8750e;
            boolean d5 = aVar.d(context, str, this.f8733e.a(context), this, 4225, executor);
            this.f8731c = d5;
            if (d5) {
                this.f8735g.f8751f.sendMessageDelayed(this.f8735g.f8751f.obtainMessage(1, this.f8733e), this.f8735g.f8753i);
            } else {
                this.f8730b = 2;
                try {
                    j1 j1Var2 = this.f8735g;
                    j1Var2.f8752g.c(j1Var2.f8750e, this);
                } catch (IllegalArgumentException unused) {
                }
            }
        } finally {
            StrictMode.setVmPolicy(vmPolicy);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f8735g.f8749d) {
            this.f8735g.f8751f.removeMessages(1, this.f8733e);
            this.f8732d = iBinder;
            this.f8734f = componentName;
            Iterator it = this.f8729a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
            }
            this.f8730b = 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f8735g.f8749d) {
            this.f8735g.f8751f.removeMessages(1, this.f8733e);
            this.f8732d = null;
            this.f8734f = componentName;
            Iterator it = this.f8729a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
            }
            this.f8730b = 2;
        }
    }
}
