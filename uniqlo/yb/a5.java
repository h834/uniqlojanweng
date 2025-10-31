package yb;

import android.content.Context;
import android.content.Intent;
import yb.d5;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class a5<T extends Context & d5> {

    /* renamed from: a, reason: collision with root package name */
    public final T f36773a;

    public a5(T t7) {
        com.google.android.gms.common.internal.r.j(t7);
        this.f36773a = t7;
    }

    public final void a(Intent intent) {
        if (intent == null) {
            b().f37404i.a("onRebind called with null intent");
        } else {
            b().f37411w.b("onRebind called. action", intent.getAction());
        }
    }

    public final w0 b() {
        w0 w0Var = d2.a(this.f36773a, null, null).f36894q;
        d2.d(w0Var);
        return w0Var;
    }

    public final void c(Intent intent) {
        if (intent == null) {
            b().f37404i.a("onUnbind called with null intent");
        } else {
            b().f37411w.b("onUnbind called for intent. action", intent.getAction());
        }
    }
}
