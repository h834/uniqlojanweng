package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class p0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19310a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19311b;

    public p0(t9 t9Var, s8 s8Var) {
        this.f19310a = t9Var;
        this.f19311b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ln.c) obj).getClass();
        return new q0(this.f19310a, this.f19311b);
    }
}
