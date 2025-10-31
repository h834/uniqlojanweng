package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class z0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20260a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f20261b;

    public z0(t9 t9Var, s8 s8Var) {
        this.f20260a = t9Var;
        this.f20261b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((on.a) obj).getClass();
        return new a1(this.f20260a, this.f20261b);
    }
}
