package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ty implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19900a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19901b;

    public ty(t9 t9Var, d60 d60Var) {
        this.f19900a = t9Var;
        this.f19901b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((fo.t0) obj).getClass();
        return new uy(this.f19900a, this.f19901b);
    }
}
