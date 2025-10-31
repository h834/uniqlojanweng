package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class vb0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20012a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f20013b;

    public vb0(t9 t9Var, qd0 qd0Var) {
        this.f20012a = t9Var;
        this.f20013b = qd0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((co.n) obj).getClass();
        return new wb0(this.f20012a, this.f20013b);
    }
}
