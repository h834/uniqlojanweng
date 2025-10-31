package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.a;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class e0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f8527a;

    public e0(f0 f0Var) {
        this.f8527a = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.f fVar = this.f8527a.f8546a.f8555b;
        fVar.disconnect(fVar.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
