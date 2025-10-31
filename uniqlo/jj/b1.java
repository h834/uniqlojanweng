package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class b1 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18154a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18155b;

    public b1(t9 t9Var, s8 s8Var) {
        this.f18154a = t9Var;
        this.f18155b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((on.d) obj).getClass();
        return new c1(this.f18154a, this.f18155b);
    }
}
