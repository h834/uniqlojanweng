package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class fb0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18555a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f18556b;

    public fb0(t9 t9Var, qd0 qd0Var) {
        this.f18555a = t9Var;
        this.f18556b = qd0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((bo.a) obj).getClass();
        return new gb0(this.f18555a, this.f18556b);
    }
}
