package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class q2 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19392a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19393b;

    public q2(t9 t9Var, s8 s8Var) {
        this.f19392a = t9Var;
        this.f19393b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((xn.g) obj).getClass();
        return new r2(this.f19392a, this.f19393b);
    }
}
