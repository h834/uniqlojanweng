package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class va0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20009a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f20010b;

    public va0(t9 t9Var, qd0 qd0Var) {
        this.f20009a = t9Var;
        this.f20010b = qd0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ho.c) obj).getClass();
        return new wa0(this.f20009a, this.f20010b);
    }
}
