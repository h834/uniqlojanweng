package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class sx implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19656a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19657b;

    public sx(t9 t9Var, d60 d60Var) {
        this.f19656a = t9Var;
        this.f19657b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((sn.j) obj).getClass();
        return new tx(this.f19656a, this.f19657b);
    }
}
