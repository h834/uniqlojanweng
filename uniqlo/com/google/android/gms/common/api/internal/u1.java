package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import yb.h2;
import yb.s5;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class u1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8646a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8647b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8648c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8649d;

    public u1(v1 v1Var, LifecycleCallback lifecycleCallback, String str) {
        this.f8649d = v1Var;
        this.f8648c = lifecycleCallback;
        this.f8647b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        int i10 = this.f8646a;
        String str = this.f8647b;
        Object obj = this.f8648c;
        Object obj2 = this.f8649d;
        switch (i10) {
            case 0:
                v1 v1Var = (v1) obj2;
                if (v1Var.g0 > 0) {
                    LifecycleCallback lifecycleCallback = (LifecycleCallback) obj;
                    Bundle bundle2 = v1Var.f8655h0;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle(str);
                    } else {
                        bundle = null;
                    }
                    lifecycleCallback.onCreate(bundle);
                }
                if (v1Var.g0 >= 2) {
                    ((LifecycleCallback) obj).onStart();
                }
                if (v1Var.g0 >= 3) {
                    ((LifecycleCallback) obj).onResume();
                }
                if (v1Var.g0 >= 4) {
                    ((LifecycleCallback) obj).onStop();
                }
                if (v1Var.g0 >= 5) {
                    ((LifecycleCallback) obj).onDestroy();
                    return;
                }
                return;
            default:
                h2 h2Var = (h2) obj;
                Bundle bundle3 = (Bundle) obj2;
                h2Var.getClass();
                boolean isEmpty = bundle3.isEmpty();
                s5 s5Var = h2Var.f36980a;
                if (isEmpty) {
                    yb.j jVar = s5Var.f37279c;
                    s5.t(jVar);
                    jVar.s0(str);
                    return;
                } else {
                    yb.j jVar2 = s5Var.f37279c;
                    s5.t(jVar2);
                    jVar2.b0(bundle3, str);
                    yb.j jVar3 = s5Var.f37279c;
                    s5.t(jVar3);
                    jVar3.H(str, bundle3);
                    return;
                }
        }
    }

    public /* synthetic */ u1(h2 h2Var, Bundle bundle, String str) {
        this.f8648c = h2Var;
        this.f8649d = bundle;
        this.f8647b = str;
    }
}
