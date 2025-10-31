package com.google.android.gms.common.api.internal;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class d0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8524a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g0 f8525b;

    public d0(g0 g0Var, int i10) {
        this.f8525b = g0Var;
        this.f8524a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8525b.i(this.f8524a);
    }
}
