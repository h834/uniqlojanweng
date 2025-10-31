package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class xa0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20147a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f20148b;

    public xa0(t9 t9Var, qd0 qd0Var) {
        this.f20147a = t9Var;
        this.f20148b = qd0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ho.d) obj).getClass();
        return new ya0(this.f20147a, this.f20148b);
    }
}
