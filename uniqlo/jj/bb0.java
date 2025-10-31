package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class bb0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18180a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f18181b;

    public bb0(t9 t9Var, qd0 qd0Var) {
        this.f18180a = t9Var;
        this.f18181b = qd0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((dp.m) obj).getClass();
        return new cb0(this.f18180a, this.f18181b);
    }
}
