package com.google.android.gms.common.api.internal;

import android.util.Log;
import yb.d2;
import yb.e6;
import yb.i3;
import yb.j4;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class x0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8660a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8661b;

    public /* synthetic */ x0(Object obj, int i10) {
        this.f8660a = i10;
        this.f8661b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8660a) {
            case 0:
                ((j0) ((a1) this.f8661b).f8513g).b(new fb.b(4));
                return;
            case 1:
                ((j4) this.f8661b).f37056s = null;
                return;
            case 2:
                d2 d2Var = (d2) this.f8661b;
                e6 e6Var = d2Var.f36897t;
                d2.c(e6Var);
                if (!e6Var.A0()) {
                    yb.w0 w0Var = d2Var.f36894q;
                    d2.d(w0Var);
                    w0Var.f37407r.a("registerTrigger called but app not eligible");
                    return;
                } else {
                    i3 i3Var = d2Var.f36900x;
                    d2.b(i3Var);
                    new Thread(new eb.o(i3Var, 3)).start();
                    return;
                }
            default:
                cc.a aVar = (cc.a) this.f8661b;
                synchronized (aVar.f7329a) {
                    if (aVar.b()) {
                        Log.e("WakeLock", String.valueOf(aVar.f7337j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                        aVar.d();
                        if (aVar.b()) {
                            aVar.f7331c = 1;
                            aVar.e();
                            return;
                        }
                        return;
                    }
                    return;
                }
        }
    }
}
