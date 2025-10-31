package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class fy implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18591a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18592b;

    public fy(t9 t9Var, d60 d60Var) {
        this.f18591a = t9Var;
        this.f18592b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((xn.c) obj).getClass();
        return new gy(this.f18591a, this.f18592b);
    }
}
