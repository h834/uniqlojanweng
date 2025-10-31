package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.internal.common.zzi;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class j1 extends i {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f8749d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final Context f8750e;

    /* renamed from: f, reason: collision with root package name */
    public volatile zzi f8751f;

    /* renamed from: g, reason: collision with root package name */
    public final lb.a f8752g;
    public final long h;

    /* renamed from: i, reason: collision with root package name */
    public final long f8753i;

    /* renamed from: j, reason: collision with root package name */
    public volatile Executor f8754j;

    public j1(Context context, Looper looper) {
        i1 i1Var = new i1(this);
        this.f8750e = context.getApplicationContext();
        this.f8751f = new zzi(looper, i1Var);
        this.f8752g = lb.a.b();
        this.h = 5000L;
        this.f8753i = 300000L;
        this.f8754j = null;
    }

    @Override // com.google.android.gms.common.internal.i
    public final boolean c(g1 g1Var, z0 z0Var, String str, Executor executor) {
        boolean z10;
        synchronized (this.f8749d) {
            try {
                h1 h1Var = (h1) this.f8749d.get(g1Var);
                if (executor == null) {
                    executor = this.f8754j;
                }
                if (h1Var == null) {
                    h1Var = new h1(this, g1Var);
                    h1Var.f8729a.put(z0Var, z0Var);
                    h1Var.a(str, executor);
                    this.f8749d.put(g1Var, h1Var);
                } else {
                    this.f8751f.removeMessages(0, g1Var);
                    if (!h1Var.f8729a.containsKey(z0Var)) {
                        h1Var.f8729a.put(z0Var, z0Var);
                        int i10 = h1Var.f8730b;
                        if (i10 != 1) {
                            if (i10 == 2) {
                                h1Var.a(str, executor);
                            }
                        } else {
                            z0Var.onServiceConnected(h1Var.f8734f, h1Var.f8732d);
                        }
                    } else {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(g1Var.toString()));
                    }
                }
                z10 = h1Var.f8731c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }
}
