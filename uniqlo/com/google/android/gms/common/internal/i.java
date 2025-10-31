package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f8736a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static j1 f8737b;

    /* renamed from: c, reason: collision with root package name */
    public static HandlerThread f8738c;

    @NonNull
    public static j1 a(@NonNull Context context) {
        synchronized (f8736a) {
            if (f8737b == null) {
                f8737b = new j1(context.getApplicationContext(), context.getMainLooper());
            }
        }
        return f8737b;
    }

    public final void b(@NonNull String str, @NonNull String str2, @NonNull z0 z0Var, boolean z10) {
        g1 g1Var = new g1(str, str2, z10);
        j1 j1Var = (j1) this;
        synchronized (j1Var.f8749d) {
            h1 h1Var = (h1) j1Var.f8749d.get(g1Var);
            if (h1Var != null) {
                if (h1Var.f8729a.containsKey(z0Var)) {
                    h1Var.f8729a.remove(z0Var);
                    if (h1Var.f8729a.isEmpty()) {
                        j1Var.f8751f.sendMessageDelayed(j1Var.f8751f.obtainMessage(0, g1Var), j1Var.h);
                    }
                } else {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(g1Var.toString()));
                }
            } else {
                throw new IllegalStateException("Nonexistent connection status for service config: ".concat(g1Var.toString()));
            }
        }
    }

    public abstract boolean c(g1 g1Var, z0 z0Var, String str, Executor executor);
}
