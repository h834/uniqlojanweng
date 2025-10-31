package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class t0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19663a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19664b;

    public t0(t9 t9Var, s8 s8Var) {
        this.f19663a = t9Var;
        this.f19664b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ln.a) obj).getClass();
        return new u0(this.f19663a, this.f19664b);
    }
}
