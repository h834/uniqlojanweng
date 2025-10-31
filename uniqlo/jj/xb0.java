package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class xb0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20150a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f20151b;

    public xb0(t9 t9Var, qd0 qd0Var) {
        this.f20150a = t9Var;
        this.f20151b = qd0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ap.g) obj).getClass();
        return new yb0(this.f20150a, this.f20151b);
    }
}
