package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class i1 implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j1 f8742a;

    public /* synthetic */ i1(j1 j1Var) {
        this.f8742a = j1Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 != 0) {
            if (i10 != 1) {
                return false;
            }
            synchronized (this.f8742a.f8749d) {
                g1 g1Var = (g1) message.obj;
                h1 h1Var = (h1) this.f8742a.f8749d.get(g1Var);
                if (h1Var != null && h1Var.f8730b == 3) {
                    Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback ".concat(String.valueOf(g1Var)), new Exception());
                    ComponentName componentName = h1Var.f8734f;
                    if (componentName == null) {
                        g1Var.getClass();
                        componentName = null;
                    }
                    if (componentName == null) {
                        String str = g1Var.f8727b;
                        r.j(str);
                        componentName = new ComponentName(str, "unknown");
                    }
                    h1Var.onServiceDisconnected(componentName);
                }
            }
            return true;
        }
        synchronized (this.f8742a.f8749d) {
            try {
                g1 g1Var2 = (g1) message.obj;
                h1 h1Var2 = (h1) this.f8742a.f8749d.get(g1Var2);
                if (h1Var2 != null && h1Var2.f8729a.isEmpty()) {
                    if (h1Var2.f8731c) {
                        h1Var2.f8735g.f8751f.removeMessages(1, h1Var2.f8733e);
                        j1 j1Var = h1Var2.f8735g;
                        j1Var.f8752g.c(j1Var.f8750e, h1Var2);
                        h1Var2.f8731c = false;
                        h1Var2.f8730b = 2;
                    }
                    this.f8742a.f8749d.remove(g1Var2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
