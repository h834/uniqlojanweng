package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.api.internal.x0;
import com.google.android.gms.internal.measurement.zzpn;
import yb.a2;
import yb.b0;
import yb.d2;
import yb.w0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class zzp extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final d2 f8914a;

    public zzp(d2 d2Var) {
        this.f8914a = d2Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        d2 d2Var = this.f8914a;
        if (intent == null) {
            w0 w0Var = d2Var.f36894q;
            d2.d(w0Var);
            w0Var.f37407r.a("App receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            w0 w0Var2 = d2Var.f36894q;
            d2.d(w0Var2);
            w0Var2.f37407r.a("App receiver called with null action");
        } else if (!action.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
            w0 w0Var3 = d2Var.f36894q;
            d2.d(w0Var3);
            w0Var3.f37407r.a("App receiver called with unknown action");
        } else if (zzpn.zza() && d2Var.f36892i.v(null, b0.H0)) {
            w0 w0Var4 = d2Var.f36894q;
            d2.d(w0Var4);
            w0Var4.f37411w.a("App receiver notified triggers are available");
            a2 a2Var = d2Var.f36895r;
            d2.d(a2Var);
            a2Var.r(new x0(d2Var, 2));
        }
    }
}
