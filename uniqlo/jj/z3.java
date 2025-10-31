package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class z3 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20270a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f20271b;

    public z3(t9 t9Var, s8 s8Var) {
        this.f20270a = t9Var;
        this.f20271b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((xo.c) obj).getClass();
        return new a4(this.f20270a, this.f20271b);
    }
}
