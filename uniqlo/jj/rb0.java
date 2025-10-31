package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class rb0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19503a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f19504b;

    public rb0(t9 t9Var, qd0 qd0Var) {
        this.f19503a = t9Var;
        this.f19504b = qd0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((xo.c) obj).getClass();
        return new sb0(this.f19503a, this.f19504b);
    }
}
