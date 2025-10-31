package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ra0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19500a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f19501b;

    public ra0(t9 t9Var, qd0 qd0Var) {
        this.f19500a = t9Var;
        this.f19501b = qd0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((jn.e) obj).getClass();
        return new sa0(this.f19500a, this.f19501b);
    }
}
