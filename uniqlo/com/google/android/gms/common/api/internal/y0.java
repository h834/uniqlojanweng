package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.k;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class y0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ bc.l f8664a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a1 f8665b;

    public y0(a1 a1Var, bc.l lVar) {
        this.f8665b = a1Var;
        this.f8664a = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        com.google.android.gms.common.internal.k m1Var;
        com.google.android.gms.common.internal.k kVar;
        Set<Scope> set;
        bc.l lVar = this.f8664a;
        fb.b bVar = lVar.f6702b;
        boolean z11 = true;
        if (bVar.f13669b == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        a1 a1Var = this.f8665b;
        if (z10) {
            com.google.android.gms.common.internal.l0 l0Var = lVar.f6703c;
            com.google.android.gms.common.internal.r.j(l0Var);
            fb.b bVar2 = l0Var.f8759c;
            if (bVar2.f13669b != 0) {
                z11 = false;
            }
            if (!z11) {
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(bVar2)), new Exception());
                ((j0) a1Var.f8513g).b(bVar2);
                a1Var.f8512f.disconnect();
                return;
            }
            z0 z0Var = a1Var.f8513g;
            IBinder iBinder = l0Var.f8758b;
            if (iBinder == null) {
                kVar = null;
            } else {
                int i10 = k.a.f8755a;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface instanceof com.google.android.gms.common.internal.k) {
                    m1Var = (com.google.android.gms.common.internal.k) queryLocalInterface;
                } else {
                    m1Var = new com.google.android.gms.common.internal.m1(iBinder);
                }
                kVar = m1Var;
            }
            j0 j0Var = (j0) z0Var;
            j0Var.getClass();
            if (kVar != null && (set = a1Var.f8510d) != null) {
                j0Var.f8580c = kVar;
                j0Var.f8581d = set;
                if (j0Var.f8582e) {
                    j0Var.f8578a.getRemoteService(kVar, set);
                }
            } else {
                Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                j0Var.b(new fb.b(4));
            }
        } else {
            ((j0) a1Var.f8513g).b(bVar);
        }
        a1Var.f8512f.disconnect();
    }
}
