package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.api.a;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class i0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fb.b f8570a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f8571b;

    public i0(j0 j0Var, fb.b bVar) {
        this.f8571b = j0Var;
        this.f8570a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        com.google.android.gms.common.internal.k kVar;
        j0 j0Var = this.f8571b;
        g0 g0Var = (g0) j0Var.f8583f.f8541r.get(j0Var.f8579b);
        if (g0Var == null) {
            return;
        }
        fb.b bVar = this.f8570a;
        if (bVar.f13669b == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            j0Var.f8582e = true;
            a.f fVar = j0Var.f8578a;
            if (fVar.requiresSignIn()) {
                if (j0Var.f8582e && (kVar = j0Var.f8580c) != null) {
                    fVar.getRemoteService(kVar, j0Var.f8581d);
                    return;
                }
                return;
            }
            try {
                fVar.getRemoteService(null, fVar.getScopesForConnectionlessNonSignIn());
                return;
            } catch (SecurityException e10) {
                Log.e("GoogleApiManager", "Failed to get service from broker. ", e10);
                fVar.disconnect("Failed to get service from broker.");
                g0Var.p(new fb.b(10), null);
                return;
            }
        }
        g0Var.p(bVar, null);
    }
}
