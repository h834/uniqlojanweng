package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class p3 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19320a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19321b;

    public p3(t9 t9Var, s8 s8Var) {
        this.f19320a = t9Var;
        this.f19321b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.o0) obj).getClass();
        return new q3(this.f19320a, this.f19321b);
    }
}
